package com.example.myrecyclearview

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.myrecyclearview.databinding.ItemListBinding

class FlagAdapter(private val flagList: List<FlagModel>) :
    RecyclerView.Adapter<FlagAdapter.FlagViewHolder>() {

    inner class FlagViewHolder(val binding: ItemListBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FlagViewHolder {
        val binding = ItemListBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return FlagViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FlagViewHolder, position: Int) {
        val flag = flagList[position]
        holder.binding.countryName.text = flag.countryName
        holder.binding.countrySubtitle.text = flag.countrySubtitle

        // 🔹 Load online image with Glide
        Glide.with(holder.itemView.context)
            .load(flag.countryFlagUrl)       // Online image URL
            // optional: shown while loading
            .error(R.drawable.bd_map)        // optional: shown if error
            .into(holder.binding.cIV)
    }

    override fun getItemCount(): Int {
        return flagList.size
    }
}
