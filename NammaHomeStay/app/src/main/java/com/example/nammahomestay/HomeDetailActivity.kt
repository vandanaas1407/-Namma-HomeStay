package com.example.nammahomestay

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home_detail)
        val btnEditMenu = findViewById<Button>(R.id.btnEditMenu)

        btnEditMenu.setOnClickListener {

            val view = layoutInflater.inflate(R.layout.dialog_edit_menu, null)

            val etMenu = view.findViewById<EditText>(R.id.etMenu)
            val btnSaveMenu = view.findViewById<Button>(R.id.btnSaveMenu)

            val dialog = AlertDialog.Builder(this)
                .setView(view)
                .create()

            dialog.show()

            btnSaveMenu.setOnClickListener {

                val newMenu = etMenu.text.toString()

                if (newMenu.isEmpty()) {
                    Toast.makeText(this, "Enter menu", Toast.LENGTH_SHORT).show()
                } else {
                    val tvMenu = findViewById<TextView>(R.id.tvMenu)

                    tvMenu.text = "🍽 $newMenu"

                    Toast.makeText(this, "Menu Updated ✅", Toast.LENGTH_SHORT).show()

                    dialog.dismiss()
                }
            }
        }

        // =============================
        // 🔹 VIEWS
        // =============================
        val tvHomeName = findViewById<TextView>(R.id.tvHomeName)
        val tvLocation = findViewById<TextView>(R.id.tvLocation)
        val tvMenu = findViewById<TextView>(R.id.tvMenu)
        val recyclerRooms = findViewById<RecyclerView>(R.id.recyclerRooms)
        val recyclerImages = findViewById<RecyclerView>(R.id.recyclerImages)
        val btnCall = findViewById<Button>(R.id.btnCall)
        val btnBook = findViewById<Button>(R.id.btnBook)
        val btnViewBookings = findViewById<Button>(R.id.btnViewBookings)

        // =============================
        // 🔹 DATA FROM INTENT
        // =============================
        val homeName = intent.getStringExtra("name") ?: "Homestay"
        val menu = intent.getStringExtra("menu") ?: "No menu"
        val location = intent.getStringExtra("location") ?: "Chikmagalur"

        tvHomeName.text = homeName
        tvLocation.text = "📍 $location"
        tvMenu.text = "🍽 $menu"

        // =============================
        // 🔥 IMAGE GALLERY
        // =============================
        recyclerImages.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

        val imageList = arrayListOf(
            "https://images.unsplash.com/photo-1566073771259-6a8506099945",
            "https://images.unsplash.com/photo-1505691938895-1758d7feb511",
            "https://images.unsplash.com/photo-1522708323590-d24dbb6b0267"
        )

        val imageAdapter = ImageAdapter(imageList)
        recyclerImages.adapter = imageAdapter

        // =============================
        // 🔥 ROOM LIST
        // =============================
        recyclerRooms.layoutManager = LinearLayoutManager(this)

        val roomList = listOf(
            Room("AC Room", "₹1500/night"),
            Room("Non-AC Room", "₹900/night"),
            Room("Family Room", "₹2500/night")
        )

        val roomAdapter = RoomAdapter(roomList)
        recyclerRooms.adapter = roomAdapter

        // =============================
        // 📞 CALL BUTTON
        // =============================
        btnCall.setOnClickListener {
            Toast.makeText(this, "Calling owner...", Toast.LENGTH_SHORT).show()
        }

        // =============================
        // 📅 BOOK BUTTON (IMPORTANT 🔥)
        // =============================
        btnBook.setOnClickListener {

            val view = layoutInflater.inflate(R.layout.dialog_booking, null)

            val etName = view.findViewById<EditText>(R.id.etName)
            val etPhone = view.findViewById<EditText>(R.id.etPhone)
            val etDate = view.findViewById<EditText>(R.id.etDate)
            val btnConfirm = view.findViewById<Button>(R.id.btnConfirm)

            val dialog = AlertDialog.Builder(this)
                .setView(view)
                .create()

            dialog.show()

            btnConfirm.setOnClickListener {

                val name = etName.text.toString()
                val phone = etPhone.text.toString()
                val date = etDate.text.toString()

                if (name.isEmpty() || phone.isEmpty() || date.isEmpty()) {
                    Toast.makeText(this, "Fill all details", Toast.LENGTH_SHORT).show()
                } else {

                    // ✅ SAVE BOOKING (THIS WAS MISSING BEFORE)
                    val booking = Booking(
                        name = name,
                        phone = phone,
                        date = date,
                        homeName = tvHomeName.text.toString()
                    )

                    BookingManager.bookings.add(booking)

                    Toast.makeText(this, "Booking Saved ✅", Toast.LENGTH_SHORT).show()

                    dialog.dismiss()
                }
            }
        }

        // =============================
        // 📋 VIEW BOOKINGS BUTTON
        // =============================
        btnViewBookings.setOnClickListener {
            startActivity(Intent(this, BookingListActivity::class.java))
        }
    }
}