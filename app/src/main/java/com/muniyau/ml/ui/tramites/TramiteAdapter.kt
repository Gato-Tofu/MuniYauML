package com.muniyau.ml.ui.tramites

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.muniyau.ml.data.EstadoTramite
import com.muniyau.ml.data.Tramite
import com.muniyau.ml.databinding.ItemTramiteBinding

class TramiteAdapter(private var items: List<Tramite>) :
    RecyclerView.Adapter<TramiteAdapter.VH>() {

    inner class VH(val binding: ItemTramiteBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemTramiteBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val t = items[position]
        with(holder.binding) {
            tvExpediente.text = t.id
            tvTipo.text = t.tipo
            tvCiudadano.text = t.ciudadano
            tvArea.text = t.area
            tvIngreso.text = t.ingreso
            tvScore.text = t.score.toString()
            progressScore.progress = t.score
            tvEstado.text = t.estado.label

            val scoreColor = when {
                t.score >= 80 -> Color.parseColor("#DC2626")
                t.score >= 60 -> Color.parseColor("#D97706")
                else -> Color.parseColor("#16A34A")
            }
            tvScore.setTextColor(scoreColor)

            val (estadoBg, estadoText) = when (t.estado) {
                EstadoTramite.APROBADO -> Pair("#DCFCE7", "#16A34A")
                EstadoTramite.EN_PROCESO -> Pair("#DBEAFE", "#2563EB")
                EstadoTramite.OBSERVADO -> Pair("#FEF3C7", "#D97706")
                EstadoTramite.RECIBIDO -> Pair("#F3F4F6", "#6B7280")
            }
            tvEstado.setBackgroundColor(Color.parseColor(estadoBg))
            tvEstado.setTextColor(Color.parseColor(estadoText))
        }
    }

    override fun getItemCount() = items.size

    fun updateData(new: List<Tramite>) {
        items = new
        notifyDataSetChanged()
    }
}
