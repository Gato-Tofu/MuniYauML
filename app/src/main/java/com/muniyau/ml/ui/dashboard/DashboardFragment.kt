package com.muniyau.ml.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.muniyau.ml.data.EstadoTramite
import com.muniyau.ml.data.SampleData
import com.muniyau.ml.databinding.FragmentDashboardBinding
import com.muniyau.ml.ui.tramites.TramiteAdapter

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupMetrics()
        setupQueue()
    }

    private fun setupMetrics() {
        val tramites = SampleData.tramites
        val hoy = tramites.size
        val resueltos = tramites.count { it.estado == EstadoTramite.APROBADO }
        val pendientes = tramites.count { it.estado != EstadoTramite.APROBADO }
        val criticos = tramites.count { it.score >= 80 && it.estado != EstadoTramite.APROBADO }

        binding.tvTramitesHoy.text = hoy.toString()
        binding.tvResueltos.text = resueltos.toString()
        binding.tvPendientes.text = pendientes.toString()
        binding.tvCriticos.text = criticos.toString()
        binding.tvTiempoPromedio.text = "18 min"
        binding.tvAccuracyNlp.text = "91%"
        binding.tvAccuracyRf.text = "89%"
        binding.tvOcrProcesados.text = "847 docs"
    }

    private fun setupQueue() {
        val cola = SampleData.tramites
            .filter { it.estado != EstadoTramite.APROBADO }
            .sortedByDescending { it.score }
            .take(5)

        binding.rvCola.layoutManager = LinearLayoutManager(requireContext())
        binding.rvCola.adapter = TramiteAdapter(cola)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
