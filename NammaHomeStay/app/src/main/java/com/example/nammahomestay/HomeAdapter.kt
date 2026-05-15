package com.example.nammahomestay

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class HomeAdapter(
    private val context: Context,
    private val list: ArrayList<Home>
) : RecyclerView.Adapter<HomeAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvName: TextView = itemView.findViewById(R.id.tvName)
        val tvDesc: TextView = itemView.findViewById(R.id.tvDescription)
        val image: ImageView = itemView.findViewById(R.id.imageView)
        val btnDelete: Button = itemView.findViewById(R.id.btnDelete)
        val btnCall: Button = itemView.findViewById(R.id.btnCall)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(context)
            .inflate(R.layout.item_home, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val item = list[position]

        holder.tvName.text = item.name
        holder.tvDesc.text = item.description

        // 🔥 Load first image
        if (!item.images.isNullOrEmpty()) {
            Glide.with(context)
                .load(item.images[0])
                .into(holder.image)
        }

        // 🔥 OPEN DETAIL PAGE
        holder.itemView.setOnClickListener {

            val intent = Intent(context, HomeDetailActivity::class.java)

            intent.putExtra("name", item.name)
            intent.putExtra("desc", item.description)
            intent.putExtra("menu", item.menu)
            intent.putExtra("phone", item.phone)
            intent.putExtra("rating", "4.5")
            intent.putExtra("location", "Chikmagalur")

            intent.putStringArrayListExtra(
                "images",
                item.images ?: ArrayList()
            )

            context.startActivity(intent)
        }

        // DELETE (optional)
        holder.btnDelete.setOnClickListener {
            list.removeAt(position)
            notifyDataSetChanged()
        }

        // CALL
        holder.btnCall.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = android.net.Uri.parse("tel:${item.phone}")
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = list.size
}