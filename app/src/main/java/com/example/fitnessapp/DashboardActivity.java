package com.example.fitnessapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DashboardActivity extends AppCompatActivity {

    TextView tvConsumed, tvBurned;
    TextView tvCalorieGoal, tvWaterGoal;
    ProgressBar pbCalories, pbWater;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        tvConsumed = findViewById(R.id.tvConsumed);
        tvBurned = findViewById(R.id.tvBurned);
        tvCalorieGoal = findViewById(R.id.tvCalorieGoal);
        tvWaterGoal = findViewById(R.id.tvWaterGoal);
        pbCalories = findViewById(R.id.pbCalories);
        pbWater = findViewById(R.id.pbWater);

        Button btnMeal = findViewById(R.id.btnMeal);
        Button btnWorkout = findViewById(R.id.btnWorkout);
        Button btnBMI = findViewById(R.id.btnBMI);
        Button btnWater = findViewById(R.id.btnWater);
        Button btnProgress = findViewById(R.id.btnProgress);

        db = new DatabaseHelper(this);

        // Get today's date
        String todayDate = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                .format(new Date());

        int consumed = db.getTodayCalories(todayDate);
        int burned = db.getBurnedCalories(todayDate);
        int water = db.getTodayWater(todayDate);

        tvConsumed.setText("Calories Consumed: " + consumed);
        tvBurned.setText("Calories Burned: " + burned);
        // ===== GOALS + PROGRESS BAR LOGIC =====
        int calorieGoal = db.getCalorieGoal();
        int waterGoal = db.getWaterGoal();

        int todayWater = db.getTodayWater(todayDate);

        int caloriePercent = (int) ((consumed * 100.0f) / calorieGoal);
        int waterPercent = (int) ((todayWater * 100.0f) / waterGoal);

        tvCalorieGoal.setText("Calories: " + consumed + " / " + calorieGoal);
        tvWaterGoal.setText("Water: " + todayWater + " / " + waterGoal + " ml");

        pbCalories.setProgress(Math.min(caloriePercent, 100));
        pbWater.setProgress(Math.min(waterPercent, 100));


        btnMeal.setOnClickListener(v ->
                startActivity(new Intent(this, MealActivity.class)));

        btnWorkout.setOnClickListener(v ->
                startActivity(new Intent(this, WorkoutActivity.class)));

        btnBMI.setOnClickListener(v ->
                startActivity(new Intent(this, BMIActivity.class)));

        btnWater.setOnClickListener(v ->
                startActivity(new Intent(this, WaterActivity.class)));

        btnProgress.setOnClickListener(v ->
                startActivity(new Intent(this, ProgressActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();

        String todayDate = new SimpleDateFormat(
                "dd/MM/yyyy", Locale.getDefault()).format(new Date());

        // Fetch today's data
        int consumed = db.getTodayCalories(todayDate);
        int burned = db.getBurnedCalories(todayDate);
        int todayWater = db.getTodayWater(todayDate);

        // Update base texts
        tvConsumed.setText("Calories Consumed: " + consumed);
        tvBurned.setText("Calories Burned: " + burned);

        // Fetch goals (DECLARE ONLY ONCE)
        int calorieGoal = db.getCalorieGoal();
        int waterGoal = db.getWaterGoal();

        // Calculate percentages
        int caloriePercent = (int) ((consumed * 100.0f) / calorieGoal);
        int waterPercent = (int) ((todayWater * 100.0f) / waterGoal);

        // Update goal texts
        tvCalorieGoal.setText("Calories: " + consumed + " / " + calorieGoal);
        tvWaterGoal.setText("Water: " + todayWater + " / " + waterGoal + " ml");

        // Update progress bars
        pbCalories.setProgress(Math.min(caloriePercent, 100));
        pbWater.setProgress(Math.min(waterPercent, 100));
    }


}
