package com.muniyau.ml.ui.alertas

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.muniyau.ml.data.AlertaItem
import com.muniyau.ml.data.TipoAlerta
import com.muniyau.ml.databinding.ItemAlertaBinding

class AlertaAdapter(private var items: List<AlertaItem>) :
    RecyclerView.Adapter<AlertaAdapter.VH>() {

    inner class VH(val binding: ItemAlertaBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemAlertaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val alerta = items[position]
        with(holder.binding) {
            tvTitulo.text = alerta.titulo
            tvDescripcion.text = alerta.descripcion
            tvTiempo.text = alerta.tiempo

            val (iconEmoji, bgColor, textColor) = when (alerta.tipo) {
                TipoAlerta.CRITICA -> Triple("🔴", "#FEE2E2", "#DC2626")
                TipoAlerta.VENCIMIENTO -> Triple("⚠️", "#FEF3C7", "#D97706")
                TipoAlerta.INFO -> Triple("ℹ️", "#DBEAFE", "#2563EB")
            }
            tvIcono.text = iconEmoji
            cardAlerta.setCardBackgroundColor(Color.parseColor(bgColor))
            tvTitulo.setTextColor(Color.parseColor(textColor))
        }
    }

    override fun getItemCount() = items.size

    fun updateData(new: List<AlertaItem>) {
        items = new
        notifyDataSetChanged()
    }
}
