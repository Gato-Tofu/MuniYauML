package com.muniyau.ml.ui.alertas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.muniyau.ml.data.SampleData
import com.muniyau.ml.data.TipoAlerta
import com.muniyau.ml.databinding.FragmentAlertasBinding

class AlertasFragment : Fragment() {

    private var _binding: FragmentAlertasBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: AlertaAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAlertasBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = AlertaAdapter(SampleData.alertas)
        binding.rvAlertas.layoutManager = LinearLayoutManager(requireContext())
        binding.rvAlertas.adapter = adapter

        binding.chipTodas.setOnClickListener { adapter.updateData(SampleData.alertas) }
        binding.chipCriticas.setOnClickListener {
            adapter.updateData(SampleData.alertas.filter { it.tipo == TipoAlerta.CRITICA })
        }
        binding.chipVencimiento.setOnClickListener {
            adapter.updateData(SampleData.alertas.filter { it.tipo == TipoAlerta.VENCIMIENTO })
        }
        binding.chipInfo.setOnClickListener {
            adapter.updateData(SampleData.alertas.filter { it.tipo == TipoAlerta.INFO })
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
