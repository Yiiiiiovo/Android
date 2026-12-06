package com.example.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

/** RecyclerView 适配器：展示动物图片与名称，点击回调名称。 */
class AnimalAdapter(
    private val items: MutableList<Pair<String, Int>>,
    private val onClick: (String) -> Unit
) : RecyclerView.Adapter<AnimalAdapter.Holder>() {

    class Holder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.tvRecyclerName)
        val image: ImageView = view.findViewById(R.id.ivRecyclerAnimal)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_recycler, parent, false)
        return Holder(view)
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val item = items[position]
        holder.name.text = item.first
        holder.image.setImageResource(item.second)
        holder.itemView.setOnClickListener { onClick(item.first) }
    }

    override fun getItemCount(): Int = items.size
}
