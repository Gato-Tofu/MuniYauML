package com.muniyau.ml.ui.portal

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.muniyau.ml.data.SampleData
import com.muniyau.ml.databinding.FragmentPortalBinding
import com.muniyau.ml.network.MlRepository
import kotlinx.coroutines.launch

class PortalFragment : Fragment() {

    private var _binding: FragmentPortalBinding? = null
    private val binding get() = _binding!!
    private val repository = MlRepository()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentPortalBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnConsultar.setOnClickListener { consultarEstado() }
        binding.btnPreguntarIa.setOnClickListener { preguntarIA() }
        binding.cardEstado.visibility = View.GONE
        binding.cardIaResult.visibility = View.GONE

        binding.tvHint.text = "Prueba con: 70123456 · 45678901 · YAU-2025-0031"
    }

    private fun consultarEstado() {
        val query = binding.etConsulta.text.toString().trim()
        if (query.isEmpty()) {
            Toast.makeText(requireContext(), "Ingresa tu DNI o número de expediente", Toast.LENGTH_SHORT).show()
            return
        }

        val data = SampleData.portalData[query]
        if (data == null) {
            binding.cardEstado.visibility = View.VISIBLE
            binding.tvNombrePortal.text = "No encontrado"
            binding.tvExpedientePortal.text = "No se encontraron trámites para: $query"
            binding.tvTipoPortal.text = ""
            binding.rvEstados.visibility = View.GONE
            return
        }

        binding.tvNombrePortal.text = data.nombre
        binding.tvExpedientePortal.text = "${data.expediente} · Ingresado: ${data.ingreso}"
        binding.tvTipoPortal.text = data.tipo

        binding.rvEstados.layoutManager = LinearLayoutManager(requireContext())
        binding.rvEstados.adapter = PasoEstadoAdapter(data.estados)
        binding.rvEstados.visibility = View.VISIBLE
        binding.cardEstado.visibility = View.VISIBLE
    }

    private fun preguntarIA() {
        val pregunta = binding.etPreguntaIa.text.toString().trim()
        if (pregunta.isEmpty()) {
            Toast.makeText(requireContext(), "Escribe tu pregunta", Toast.LENGTH_SHORT).show()
            return
        }

        binding.btnPreguntarIa.isEnabled = false
        binding.btnPreguntarIa.text = "Consultando..."
        binding.progressIa.visibility = View.VISIBLE
        binding.cardIaResult.visibility = View.GONE

        lifecycleScope.launch {
            val result = repository.consultarPortalIA(pregunta)
            binding.btnPreguntarIa.isEnabled = true
            binding.btnPreguntarIa.text = "Preguntar a la IA"
            binding.progressIa.visibility = View.GONE

            result.onSuccess { respuesta ->
                binding.tvIaResult.text = respuesta
                binding.cardIaResult.visibility = View.VISIBLE
            }
            result.onFailure { error ->
                val errorMessage = error.message ?: "Error desconocido"
                Toast.makeText(requireContext(), "Error IA: $errorMessage", Toast.LENGTH_LONG).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
