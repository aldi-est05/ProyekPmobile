package com.example.proyek

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class NotificationFragment : Fragment() {

    private val db = FirebaseDatabase.getInstance()
    private val list = mutableListOf<NotificationModel>()
    private lateinit var adapter: NotificationAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val v = inflater.inflate(R.layout.fragment_notification, container, false)

        val rv = v.findViewById<RecyclerView>(R.id.rvNotification)
        rv.layoutManager = LinearLayoutManager(context)
        adapter = NotificationAdapter(list)
        rv.adapter = adapter

        loadData()
        return v
    }

    private fun loadData() {
        db.reference.child("notifications")
            .orderByChild("createdAt")
            .addValueEventListener(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    list.clear()
                    for (s in snapshot.children) {
                        val d = s.getValue(NotificationModel::class.java)
                        d?.let { list.add(it) }
                    }
                    list.reverse() // terbaru di atas
                    adapter.notifyDataSetChanged()
                }

                override fun onCancelled(error: DatabaseError) {}
            })
    }
}

