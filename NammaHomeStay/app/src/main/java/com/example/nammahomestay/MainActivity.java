package com.example.nammahomestay;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText etHomeName, etDescription, etMenu, etPhone;
    Button btnUpload, btnSave, btnView;

    Uri imageUri;
    int PICK_IMAGE = 1;

    FirebaseFirestore db;

    ArrayList<String> imageList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etHomeName = findViewById(R.id.etHomeName);
        etDescription = findViewById(R.id.etDescription);
        etMenu = findViewById(R.id.etMenu);
        etPhone = findViewById(R.id.etPhone);

        btnUpload = findViewById(R.id.btnUpload);
        btnSave = findViewById(R.id.btnSave);
        btnView = findViewById(R.id.btnView);

        db = FirebaseFirestore.getInstance();

        // Upload image
        btnUpload.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            startActivityForResult(intent, PICK_IMAGE);
        });

        // Save profile
        btnSave.setOnClickListener(v -> {

            String name = etHomeName.getText().toString();
            String description = etDescription.getText().toString();
            String menu = etMenu.getText().toString();
            String phone = etPhone.getText().toString();

            Home home = new Home(); // ✅ FIXED

            home.name = name;
            home.description = description;
            home.menu = menu;
            home.phone = phone;
            home.images = imageList;

            db.collection("homes")
                    .add(home)
                    .addOnSuccessListener(documentReference ->
                            Toast.makeText(this, "Saved!", Toast.LENGTH_SHORT).show()
                    )
                    .addOnFailureListener(e ->
                            Toast.makeText(this, "Error!", Toast.LENGTH_SHORT).show()
                    );
        });

        // View homes
        btnView.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, HomeListActivity.class));
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_IMAGE && resultCode == RESULT_OK && data != null) {
            imageUri = data.getData();
            imageList.add(imageUri.toString()); // ✅ multiple images support
        }
    }
}