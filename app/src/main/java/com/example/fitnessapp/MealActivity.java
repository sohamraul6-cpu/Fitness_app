package com.example.fitnessapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MealActivity extends AppCompatActivity {

    EditText etFood, etCalories;
    Button btnSaveMeal;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_meal);

        etFood = findViewById(R.id.etFood);
        etCalories = findViewById(R.id.etCalories);
        btnSaveMeal = findViewById(R.id.btnSaveMeal);

        db = new DatabaseHelper(this);

        btnSaveMeal.setOnClickListener(v -> {
            String food = etFood.getText().toString().trim();
            String caloriesStr = etCalories.getText().toString().trim();

            if (food.isEmpty() || caloriesStr.isEmpty()) {
                Toast.makeText(this, "Please enter food and calories", Toast.LENGTH_SHORT).show();
                return;
            }

            int calories = Integer.parseInt(caloriesStr);

            String todayDate = new SimpleDateFormat(
                    "dd/MM/yyyy", Locale.getDefault()).format(new Date());

            db.addMeal(food, calories, todayDate);

            Toast.makeText(this, "Meal saved", Toast.LENGTH_SHORT).show();
            finish(); // go back to Dashboard
        });
    }
}
