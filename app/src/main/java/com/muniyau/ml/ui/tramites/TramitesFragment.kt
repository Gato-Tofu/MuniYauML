package com.muniyau.ml.ui.tramites

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.muniyau.ml.data.EstadoTramite
import com.muniyau.ml.data.SampleData
import com.muniyau.ml.data.Tramite
import com.muniyau.ml.databinding.FragmentTramitesBinding

class TramitesFragment : Fragment() {

    private var _binding: FragmentTramitesBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: TramiteAdapter
    private var filtroEstado: EstadoTramite? = null

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentTramitesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = TramiteAdapter(SampleData.tramites)
        binding.rvTramites.layoutManager = LinearLayoutManager(requireContext())
        binding.rvTramites.adapter = adapter

        binding.etBuscar.addTextChangedListener { filtrar() }

        binding.chipTodos.setOnClickListener { filtroEstado = null; filtrar() }
        binding.chipRecibido.setOnClickListener { filtroEstado = EstadoTramite.RECIBIDO; filtrar() }
        binding.chipEnProceso.setOnClickListener { filtroEstado = EstadoTramite.EN_PROCESO; filtrar() }
        binding.chipObservado.setOnClickListener { filtroEstado = EstadoTramite.OBSERVADO; filtrar() }
        binding.chipAprobado.setOnClickListener { filtroEstado = EstadoTramite.APROBADO; filtrar() }
    }

    private fun filtrar() {
        val q = binding.etBuscar.text.toString().lowercase()
        val resultado: List<Tramite> = SampleData.tramites.filter { t ->
            val matchQ = q.isEmpty() || t.id.lowercase().contains(q) ||
                    t.ciudadano.lowercase().contains(q) ||
                    t.tipo.lowercase().contains(q) ||
                    t.dni.contains(q)
            val matchE = filtroEstado == null || t.estado == filtroEstado
            matchQ && matchE
        }
        adapter.updateData(resultado)
        binding.tvConteo.text = "${resultado.size} trámites"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
