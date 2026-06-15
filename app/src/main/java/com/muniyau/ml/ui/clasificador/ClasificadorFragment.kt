package com.muniyau.ml.ui.clasificador

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.muniyau.ml.data.SampleData
import com.muniyau.ml.databinding.FragmentClasificadorBinding
import com.muniyau.ml.network.MlRepository
import kotlinx.coroutines.launch

class ClasificadorFragment : Fragment() {

    private var _binding: FragmentClasificadorBinding? = null
    private val binding get() = _binding!!
    private val repository = MlRepository()
    private var ejemploIndex = 0

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentClasificadorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnClasificar.setOnClickListener { clasificar() }
        binding.btnEjemplo.setOnClickListener { cargarEjemplo() }
        binding.btnLimpiar.setOnClickListener { limpiar() }
        binding.btnRegistrar.setOnClickListener { registrar() }
        binding.groupResultado.visibility = View.GONE
    }

    private fun cargarEjemplo() {
        binding.etDescripcion.setText(SampleData.ejemplos[ejemploIndex % SampleData.ejemplos.size])
        ejemploIndex++
    }

    private fun clasificar() {
        val texto = binding.etDescripcion.text.toString().trim()
        if (texto.isEmpty()) {
            Toast.makeText(requireContext(), "Ingresa el texto del trámite", Toast.LENGTH_SHORT).show()
            return
        }

        setLoading(true)
        binding.groupResultado.visibility = View.GONE

        lifecycleScope.launch {
            val result = repository.clasificarTramite(texto)
            setLoading(false)

            result.onSuccess { clasificacion ->
                binding.tvTipo.text = clasificacion.tipo
                binding.tvArea.text = clasificacion.area
                binding.tvScore.text = clasificacion.prioridad.toString()
                binding.tvNivel.text = clasificacion.nivel
                binding.tvTiempo.text = clasificacion.tiempoEstimado
                binding.tvDocumentos.text = clasificacion.documentosFaltantes
                binding.tvJustificacion.text = clasificacion.justificacion

                val color = when (clasificacion.nivel) {
                    "Crítico" -> android.graphics.Color.parseColor("#DC2626")
                    "Alto" -> android.graphics.Color.parseColor("#D97706")
                    "Medio" -> android.graphics.Color.parseColor("#2563EB")
                    else -> android.graphics.Color.parseColor("#16A34A")
                }
                binding.tvScore.setTextColor(color)
                binding.tvNivel.setTextColor(color)

                val pct = clasificacion.prioridad
                binding.progressScore.progress = pct

                binding.groupResultado.visibility = View.VISIBLE
            }

            result.onFailure { error ->
                val errorMessage = error.message ?: "Error desconocido"
                Toast.makeText(requireContext(), "Error IA: $errorMessage", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun registrar() {
        Toast.makeText(
            requireContext(),
            "✅ Trámite registrado: YAU-2025-0048\nEl ciudadano recibirá notificación SMS",
            Toast.LENGTH_LONG
        ).show()
        limpiar()
    }

    private fun limpiar() {
        binding.etDescripcion.setText("")
        binding.groupResultado.visibility = View.GONE
    }

    private fun setLoading(loading: Boolean) {
        binding.btnClasificar.isEnabled = !loading
        binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        binding.btnClasificar.text = if (loading) "Analizando..." else "Clasificar con ML"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
