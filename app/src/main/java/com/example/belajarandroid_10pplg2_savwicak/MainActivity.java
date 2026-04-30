package com.example.belajarandroid_10pplg2_savwicak;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edUsernameLogin;
    EditText edPasswordLogin;
    Button buttonLogin;
    Button buttonRegister;
    SharedPrefManager sharedPrefManager;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sharedPrefManager = new SharedPrefManager(this);

        if (sharedPrefManager.isLogin()) {
            Intent intent = new Intent(MainActivity.this, ListGames.class);
            startActivity(intent);
            finish();
            return;
        }

        edUsernameLogin = findViewById(R.id.usernameLogin);
        edPasswordLogin = findViewById(R.id.passwordLogin);
        buttonLogin = findViewById(R.id.btnLogin);
        buttonRegister = findViewById(R.id.btnRegister2);

        buttonLogin.setOnClickListener(v -> {
            String username = edUsernameLogin.getText().toString().trim();
            String password = edPasswordLogin.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(MainActivity.this, "Username dan Password harus diisi!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (username.equals("admin") && password.equals("admin")) {
                sharedPrefManager.saveUser(username, password);

                Toast.makeText(MainActivity.this, "Sukses Login", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(MainActivity.this, ListGames.class);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(MainActivity.this, "Username atau Password salah", Toast.LENGTH_SHORT).show();
            }
        });

        buttonRegister.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Register.class);
            startActivity(intent);
        });
    }
}