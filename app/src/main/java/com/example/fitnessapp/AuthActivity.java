package com.example.fitnessapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class AuthActivity extends AppCompatActivity {

    Button btnLogin, btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auth);

        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);
        // 👉 LOGIN BUTTON
        btnLogin.setOnClickListener(v -> {
            Intent i = new Intent(AuthActivity.this, LoginActivity.class);
            startActivity(i);
        });

        // 👉 CREATE ACCOUNT BUTTON (THIS IS WHERE IT GOES)
        btnRegister.setOnClickListener(v -> {
            Intent i = new Intent(AuthActivity.this, RegisterActivity.class);
            startActivity(i);
        });
    }
}
