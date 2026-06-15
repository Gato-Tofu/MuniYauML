package com.muniyau.ml.ui.portal

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.muniyau.ml.data.PasoEstado
import com.muniyau.ml.databinding.ItemPasoEstadoBinding

class PasoEstadoAdapter(private val items: List<PasoEstado>) :
    RecyclerView.Adapter<PasoEstadoAdapter.VH>() {

    inner class VH(val binding: ItemPasoEstadoBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemPasoEstadoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val paso = items[position]
        with(holder.binding) {
            tvPasoLabel.text = paso.label
            tvPasoFecha.text = paso.fecha

            val dotColor = when {
                paso.done -> Color.parseColor("#16A34A")
                paso.active -> Color.parseColor("#2563EB")
                else -> Color.parseColor("#D1D5DB")
            }
            viewDot.setBackgroundColor(dotColor)

            val textColor = when {
                paso.active -> Color.parseColor("#2563EB")
                paso.done -> Color.parseColor("#374151")
                else -> Color.parseColor("#9CA3AF")
            }
            tvPasoLabel.setTextColor(textColor)

            // Línea vertical (ocultar en el último item)
            viewLine.visibility = if (position < items.size - 1) ViewGroup.VISIBLE else ViewGroup.GONE
        }
    }

    override fun getItemCount() = items.size
}
