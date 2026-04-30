package com.example.belajarandroid_10pplg2_savwicak;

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

public class login_whatsapp extends AppCompatActivity {

    public EditText usernameFeild;
    public EditText passwordFeild;
    public Button buttonLogin2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login_whatsapp);

        usernameFeild = (EditText) findViewById(R.id.usernameFeild);
        passwordFeild = (EditText) findViewById(R.id.passwordFeild);
        buttonLogin2 = (Button) findViewById(R.id.buttonLogin2);
        buttonLogin2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = usernameFeild.getText().toString();
                String password = passwordFeild.getText().toString();

                if(username.equals("admin") && password.equals("admin")){
                    Toast.makeText(login_whatsapp.this, "Sukses Login", Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(login_whatsapp.this, homepage.class);
                    intent.putExtra("username", username);

                    finish(); //biar gak ke loop loginnya bos pas di back uwu
                    startActivity(intent);
                }else {
                    Toast.makeText(login_whatsapp.this, "Login Gagal", Toast.LENGTH_SHORT).show();
                }
            }
        });



    }
}