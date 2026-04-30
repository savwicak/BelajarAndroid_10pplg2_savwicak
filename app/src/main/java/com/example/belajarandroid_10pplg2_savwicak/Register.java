package com.example.belajarandroid_10pplg2_savwicak;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Register extends AppCompatActivity {

    Button btnRegister2;
    EditText nameUsername;
    EditText nameEmail;
    EditText nameAddress;
    EditText namePhone;
    EditText namePassword;
    EditText nameConfirmPass;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        EdgeToEdge.enable(this);
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        nameUsername = (EditText) findViewById(R.id.reName);
        nameEmail = (EditText) findViewById(R.id.reEmail);
        nameAddress = (EditText) findViewById(R.id.reAddress);
        namePhone= (EditText) findViewById(R.id.rePhone);
        namePassword = (EditText) findViewById(R.id.rePassword);
        nameConfirmPass = (EditText) findViewById(R.id.reCmfPassword);


        btnRegister2 = (Button) findViewById(R.id.buttonRegis2);

        btnRegister2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = nameUsername.getText().toString();
                String email = nameEmail.getText().toString();
                String address = nameAddress.getText().toString();
                String phone = namePhone.getText().toString();
                String password = namePassword.getText().toString();
                String cmfpassword = nameConfirmPass.getText().toString();

                if(!name.isEmpty() && !email.isEmpty() && !address.isEmpty() && !phone.isEmpty() && !password.isEmpty() && !cmfpassword.isEmpty()){
                    if(!password.equals(cmfpassword)){
                        Toast.makeText(Register.this, "Password tidak sama", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    Toast.makeText(Register.this, "Sukses Login", Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(Register.this, confirmRegister.class);
                    intent.putExtra("name", name);
                    intent.putExtra("email", email);
                    intent.putExtra("address", address);
                    intent.putExtra("phone", phone);
                    intent.putExtra("password", password);

                    startActivity(intent);
                } else{
                    Toast.makeText(Register.this, "Gagal Login", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}