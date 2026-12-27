package com.example.explorelk.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.explorelk.R
import com.example.explorelk.model.TravelTip

class TravelTipAdapter(
    private val tips: List<TravelTip>
) : RecyclerView.Adapter<TravelTipAdapter.TipViewHolder>() {

    inner class TipViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgIcon: ImageView = itemView.findViewById(R.id.imgTipIcon)
        val tvTitle: TextView = itemView.findViewById(R.id.tvTipTitle)
        val tvCategory: TextView = itemView.findViewById(R.id.tvTipCategory)
        val tvDescription: TextView = itemView.findViewById(R.id.tvTipDescription)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TipViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_travel_tip, parent, false)
        return TipViewHolder(view)
    }

    override fun onBindViewHolder(holder: TipViewHolder, position: Int) {
        val tip = tips[position]
        holder.imgIcon.setImageResource(tip.iconResId)
        holder.tvTitle.text = tip.title
        holder.tvCategory.text = tip.category
        holder.tvDescription.text = tip.description
    }

    override fun getItemCount(): Int = tips.size
}