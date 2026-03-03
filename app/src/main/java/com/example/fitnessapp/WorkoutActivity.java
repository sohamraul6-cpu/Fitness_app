package com.example.fitnessapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class WorkoutActivity extends AppCompatActivity {

    EditText etWorkout, etBurned;
    Button btnSaveWorkout;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workout);

        etWorkout = findViewById(R.id.etWorkout);
        etBurned = findViewById(R.id.etBurned);
        btnSaveWorkout = findViewById(R.id.btnSaveWorkout);

        db = new DatabaseHelper(this);

        btnSaveWorkout.setOnClickListener(v -> {
            String workout = etWorkout.getText().toString().trim();
            String burnedStr = etBurned.getText().toString().trim();

            if (workout.isEmpty() || burnedStr.isEmpty()) {
                Toast.makeText(this, "Please enter workout and calories", Toast.LENGTH_SHORT).show();
                return;
            }

            int burnedCalories = Integer.parseInt(burnedStr);

            String todayDate = new SimpleDateFormat(
                    "dd/MM/yyyy", Locale.getDefault()).format(new Date());

            db.addWorkout(workout, burnedCalories, todayDate);

            Toast.makeText(this, "Workout saved", Toast.LENGTH_SHORT).show();
            finish(); // return to Dashboard
        });
    }
}

