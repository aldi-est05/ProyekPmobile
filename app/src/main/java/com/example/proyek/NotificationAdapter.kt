package com.example.proyek

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import java.text.DateFormat
import java.util.Date

class NotificationAdapter(
    private val list: List<NotificationModel>
) : RecyclerView.Adapter<NotificationAdapter.VH>() {

    inner class VH(v: View) : RecyclerView.ViewHolder(v) {
        val img: ImageView = v.findViewById(R.id.img)
        val title: TextView = v.findViewById(R.id.tvTitle)
        val location: TextView = v.findViewById(R.id.tvLocation)
        val time: TextView = v.findViewById(R.id.tvTime)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_notification, parent, false)
        return VH(view)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(h: VH, position: Int) {
        val d = list[position]

        h.title.text = "${d.type?.uppercase()} : ${d.animalName}"
        h.location.text = d.locationText
        h.time.text = DateFormat
            .getDateTimeInstance()
            .format(Date(d.createdAt ?: 0))

        Glide.with(h.itemView.context)
            .load(d.photoUrl)
            .placeholder(R.drawable.ic_image_placeholder)
            .into(h.img)
    }
}
