package com.example.belajarandroid_10pplg2_savwicak;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextClock;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class confirmRegister extends AppCompatActivity {

    Button buttonConfirm;
    TextView nameUsername;
    TextView nameEmail;
    TextView nameAddress;
    TextView namePhone;
    TextView namePassword;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_confirm_register);

        nameUsername = (TextView) findViewById(R.id.cmfName);
        nameEmail = (TextView) findViewById(R.id.cmfEmail);
        nameAddress = (TextView) findViewById(R.id.cmfAddress);
        namePhone= (TextView) findViewById(R.id.cmfPhone);
        nameEmail = (TextView) findViewById(R.id.cmfEmail);
        namePassword = (TextView) findViewById(R.id.cmfPassword);
        buttonConfirm = (Button) findViewById(R.id.buttonCmfRegis);

        String name = getIntent().getStringExtra("name");
        String email = getIntent().getStringExtra("email");
        String address = getIntent().getStringExtra("address");
        String phone = getIntent().getStringExtra("phone");
        String password = getIntent().getStringExtra("password");

        nameUsername.setText(name);
        nameEmail.setText(email);
        nameAddress.setText(address);
        namePhone.setText(phone);
        namePassword.setText(password);

    }
}