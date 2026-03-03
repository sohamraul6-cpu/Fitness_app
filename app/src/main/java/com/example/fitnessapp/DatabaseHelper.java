package com.example.fitnessapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
private static final String DB_NAME = "fitness.db";   // ✅ ADD THIS
    private static final int DB_VERSION = 7;


    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }


    @Override
    public void onCreate(SQLiteDatabase db) {

        // USERS
        db.execSQL("CREATE TABLE IF NOT EXISTS users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT," +
                "dob TEXT," +
                "email TEXT UNIQUE," +
                "password TEXT)");


        // MEALS
        db.execSQL("CREATE TABLE IF NOT EXISTS meals(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "food TEXT," +
                "calories INTEGER," +
                "date TEXT)");

        // WORKOUTS
        db.execSQL("CREATE TABLE IF NOT EXISTS workouts(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "activity TEXT," +
                "calories INTEGER," +
                "date TEXT)");

        // WATER
        db.execSQL("CREATE TABLE IF NOT EXISTS water(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "amount INTEGER," +
                "date TEXT)");

        // GOALS
        db.execSQL("CREATE TABLE IF NOT EXISTS goals(" +
                "id INTEGER PRIMARY KEY," +
                "calorieGoal INTEGER," +
                "waterGoal INTEGER)");

        // DEFAULT GOALS
        db.execSQL("INSERT OR IGNORE INTO goals(id, calorieGoal, waterGoal) VALUES(1, 2000, 3000)");
    }


    public boolean insertUser(String name, String dob, String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();

        // Check if email already exists
        Cursor c = db.rawQuery(
                "SELECT id FROM users WHERE email=?",
                new String[]{email}
        );

        if (c.moveToFirst()) {
            c.close();
            return false; // user already exists
        }
        c.close();

        ContentValues cv = new ContentValues();
        cv.put("name", name);
        cv.put("dob", dob);
        cv.put("email", email);
        cv.put("password", password);

        long res = db.insert("users", null, cv);
        return res != -1;
    }




    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS users");
        db.execSQL("DROP TABLE IF EXISTS meals");
        db.execSQL("DROP TABLE IF EXISTS workouts");
        db.execSQL("DROP TABLE IF EXISTS water");
        db.execSQL("DROP TABLE IF EXISTS goals");
        onCreate(db);
    }




    public boolean register(String email, String pass) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("email", email);
        cv.put("password", pass);

        long res = db.insert("users", null, cv);
        return res != -1;
    }


    public boolean login(String email, String pass) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT * FROM users WHERE email=? AND password=?",
                new String[]{email, pass});

        boolean result = c.moveToFirst();
        c.close();
        return result;
    }

    public void addMeal(String food, int cal, String date) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("food", food);
        cv.put("calories", cal);
        cv.put("date", date);
        db.insert("meals", null, cv);
    }

    public int getTodayCalories(String date) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT SUM(calories) FROM meals WHERE date=?",
                new String[]{date});

        int total = 0;
        if (c.moveToFirst()) total = c.getInt(0);

        c.close();   // ✅ VERY IMPORTANT
        return total;
    }

    public void addWorkout(String act, int cal, String date) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("activity", act);
        cv.put("calories", cal);
        cv.put("date", date);
        db.insert("workouts", null, cv);
    }

    public int getBurnedCalories(String date) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT SUM(calories) FROM workouts WHERE date=?",
                new String[]{date});

        int total = 0;
        if (c.moveToFirst()) total = c.getInt(0);

        c.close();   // ✅ close cursor
        return total;
    }
    // ADD WATER
    public void addWater(int amount, String date) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("amount", amount);
        cv.put("date", date);
        db.insert("water", null, cv);
    }

    // GET TODAY WATER
    public int getTodayWater(String date) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT SUM(amount) FROM water WHERE date=?",
                new String[]{date});

        int total = 0;
        if (c.moveToFirst()) total = c.getInt(0);
        c.close();
        return total;
    }
    public int getCalorieGoal() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT calorieGoal FROM goals WHERE id=1", null);
        int goal = 2000;
        if (c.moveToFirst()) goal = c.getInt(0);
        c.close();
        return goal;
    }

    public int getWaterGoal() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT waterGoal FROM goals WHERE id=1", null);
        int goal = 3000;
        if (c.moveToFirst()) goal = c.getInt(0);
        c.close();
        return goal;
    }

}
