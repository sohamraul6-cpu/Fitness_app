package com.example.fitnessapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class WaterActivity extends AppCompatActivity {

    EditText etWater;
    Button btnAddWater;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_water);

        etWater = findViewById(R.id.etWater);
        btnAddWater = findViewById(R.id.btnAddWater);
        db = new DatabaseHelper(this);

        btnAddWater.setOnClickListener(v -> {
            String waterStr = etWater.getText().toString().trim();

            if (waterStr.isEmpty()) {
                Toast.makeText(this, "Enter water amount", Toast.LENGTH_SHORT).show();
                return;
            }

            int water = Integer.parseInt(waterStr);

            String todayDate = new SimpleDateFormat(
                    "dd/MM/yyyy", Locale.getDefault()).format(new Date());

            db.addWater(water, todayDate);

            Toast.makeText(this, "Water added", Toast.LENGTH_SHORT).show();
            finish(); // back to Dashboard
        });
    }
}

