package com.example.belajarandroid_10pplg2_savwicak;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class calculatorAritmatika extends AppCompatActivity {

    EditText edAngka1;
    EditText edAngka2;
    Button btnTambah;
    Button btnKurang;
    Button btnKali;
    Button btnBagi;
    TextView teksHasil;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_calculator_aritmatika);

        edAngka1 = (EditText) findViewById(R.id.edAngka1);
        edAngka2 = (EditText) findViewById(R.id.edAngka2);

        btnTambah = (Button) findViewById(R.id.btnTambah);
        btnKurang = (Button) findViewById(R.id.btnKurang);
        btnKali = (Button) findViewById(R.id.btnKali);
        btnBagi = (Button) findViewById(R.id.btnBagi);

        teksHasil = (TextView) findViewById(R.id.teksHasil);

        btnTambah.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                hitung('+');
            }
        });


        btnKurang.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                hitung('-');
            }
        });

        btnKali.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                hitung('*');
            }
        });

        btnBagi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                hitung('/');
            }
        });

    }
    private void hitung(char operator) {

        String a1 = edAngka1.getText().toString().trim();
        String a2 = edAngka2.getText().toString().trim();

        if (a1.isEmpty() || a2.isEmpty()) {
            Toast.makeText(this, "Isi angka dulu!", Toast.LENGTH_SHORT).show();
            return;
        }

        int x = Integer.parseInt(a1);
        int y = Integer.parseInt(a2);
        int hasil = 0;

        switch (operator) {
            case '+': hasil = x + y; break;
            case '-': hasil = x - y; break;
            case '*': hasil = x * y; break;
            case '/':
                if (y == 0) {
                    Toast.makeText(this, "Tidak bisa dibagi 0", Toast.LENGTH_SHORT).show();
                    return;
                }
                float hasilBagi = x / y;
                break;
        }

//        if (hasil.equalsTo("")){
//            return;
//        }
        teksHasil.setText(String.valueOf(hasil));
    }

}