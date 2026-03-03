package com.example.fitnessapp;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.Description;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class ProgressActivity extends AppCompatActivity {

    BarChart barChart;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progress);

        barChart = findViewById(R.id.barChart);
        db = new DatabaseHelper(this);

        String todayDate = new SimpleDateFormat(
                "dd/MM/yyyy", Locale.getDefault()).format(new Date());

        int consumed = db.getTodayCalories(todayDate);
        int burned = db.getBurnedCalories(todayDate);

        ArrayList<BarEntry> entries = new ArrayList<>();
        entries.add(new BarEntry(1, consumed)); // Calories In
        entries.add(new BarEntry(2, burned));   // Calories Out

        BarDataSet dataSet = new BarDataSet(entries, "Calories");
        BarData barData = new BarData(dataSet);
        barData.setBarWidth(0.9f);

        barChart.setData(barData);
        barChart.setFitBars(true);

        Description desc = new Description();
        desc.setText("Today: Calories In vs Out");
        barChart.setDescription(desc);

        barChart.invalidate(); // refresh chart
    }
}

