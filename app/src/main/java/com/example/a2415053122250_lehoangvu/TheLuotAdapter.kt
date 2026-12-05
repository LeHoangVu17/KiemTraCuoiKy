package com.example.a2415053122250_lehoangvu

import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TheLuotAdapter(
    private val items : List<TheLuot>,
    private val onClick : (TheLuot) -> Unit
) : RecyclerView.Adapter<TheLuotAdapter.VH>() {

    class VH(val tv : TextView) : RecyclerView.ViewHolder(tv)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val tv = TextView(parent.context).apply {
            layoutParams = RecyclerView.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
            setPadding(24,24,24,24)
        }
        return VH(tv)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val t = items[position]
        holder.tv.text = "${t.maThe_2250} -${t.hoTen_2250}- ${t.soLuot_2250} -${t.tenVietTat_2250}-${t.nhomLuot_2250}"
    }

    override fun getItemCount(): Int  = items.size
    }
