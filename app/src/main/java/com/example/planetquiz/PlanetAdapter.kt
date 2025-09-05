package com.example.planetquiz
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.planetquiz.databinding.ItemPlanetBinding

class PlanetAdapter(
    private val items: List<String>,
    private val onClick: (String) -> Unit
) : RecyclerView.Adapter<PlanetAdapter.VH>() {

    inner class VH(val b: ItemPlanetBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemPlanetBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val name = items[position]
        holder.b.txt.text = name
        holder.b.root.setOnClickListener { onClick(name) }
    }

    override fun getItemCount() = items.size
}
