package com.example.explorelk.ui.adapter

import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.explorelk.R
import com.example.explorelk.model.Category
import com.google.android.material.card.MaterialCardView

class CategoryAdapter(
    private var categories: List<Category>,
    private val onCategorySelected: (Category) -> Unit
) : RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {

    private var selectedPosition = 0

    inner class CategoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val cardCategory: MaterialCardView = itemView.findViewById(R.id.cardCategory)
        val layoutCategory: LinearLayout = itemView.findViewById(R.id.layoutCategory)
        val imgIcon: ImageView = itemView.findViewById(R.id.imgCategoryIcon)
        val tvName: TextView = itemView.findViewById(R.id.tvCategoryName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_category, parent, false)
        return CategoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val category = categories[position]
        val isSelected = position == selectedPosition

        holder.tvName.text = category.name
        holder.imgIcon.setImageResource(category.iconResId)

        val context = holder.itemView.context
        if (isSelected) {
            holder.layoutCategory.setBackgroundResource(R.drawable.bg_chip_selected)
            holder.tvName.setTextColor(ContextCompat.getColor(context, R.color.white))
            holder.imgIcon.imageTintList = ColorStateList.valueOf(ContextCompat.getColor(context, R.color.accent))
            holder.cardCategory.strokeColor = ContextCompat.getColor(context, R.color.primary)
        } else {
            holder.layoutCategory.setBackgroundResource(R.drawable.bg_chip_unselected)
            holder.tvName.setTextColor(ContextCompat.getColor(context, R.color.text_color))
            holder.imgIcon.imageTintList = ColorStateList.valueOf(ContextCompat.getColor(context, R.color.primary))
            holder.cardCategory.strokeColor = ContextCompat.getColor(context, R.color.chip_bg)
        }

        holder.itemView.setOnClickListener {
            val previous = selectedPosition
            selectedPosition = holder.bindingAdapterPosition
            notifyItemChanged(previous)
            notifyItemChanged(selectedPosition)
            onCategorySelected(category)
        }
    }

    override fun getItemCount(): Int = categories.size

    fun updateCategories(newCategories: List<Category>) {
        this.categories = newCategories
        notifyDataSetChanged()
    }

    fun setSelectedCategory(categoryName: String) {
        val index = categories.indexOfFirst { it.name.equals(categoryName, ignoreCase = true) }
        if (index != -1 && index != selectedPosition) {
            val prev = selectedPosition
            selectedPosition = index
            notifyItemChanged(prev)
            notifyItemChanged(selectedPosition)
        }
    }
}