package com.example.nammahomestay

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class BookingListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking_list)

        val listView = findViewById<ListView>(R.id.listBookings)

        val bookingList = BookingManager.bookings.map {
            "${it.name} - ${it.date} - ${it.homeName}"
        }

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            bookingList
        )

        listView.adapter = adapter
    }
}