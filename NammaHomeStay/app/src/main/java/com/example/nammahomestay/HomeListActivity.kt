package com.example.nammahomestay

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore

class HomeListActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var homeList: ArrayList<Home>
    private lateinit var adapter: HomeAdapter
    private lateinit var db: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home_list)

        // RecyclerView setup
        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        homeList = ArrayList()
        adapter = HomeAdapter(this, homeList)
        recyclerView.adapter = adapter

        // Firestore
        db = FirebaseFirestore.getInstance()

        // Load data
        loadData()
    }

    private fun loadData() {

        db.collection("homes")
            .get()
            .addOnSuccessListener { result ->

                homeList.clear()

                for (doc in result) {

                    val home = doc.toObject(Home::class.java)

                    // 🔥 VERY IMPORTANT (DO NOT REMOVE THIS)
                    home.id = doc.id

                    homeList.add(home)
                }

                adapter.notifyDataSetChanged()
            }
            .addOnFailureListener {
                // optional: you can add Toast here
            }
    }
}