package com.example.belajarandroid_10pplg2_savwicak;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ListSiswa extends AppCompatActivity {
    RecyclerView recyclerView;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_siswa);

        recyclerView = (RecyclerView) findViewById(R.id.rvListSiswa);

        //membuat array list dari model siswa model
        ArrayList<SiswaModel> listDataSiswa = new ArrayList<>();

        SiswaModel siswa1 = new SiswaModel("Albay", "Absen: 1", "jati",R.drawable.male, "");
        SiswaModel siswa2 = new SiswaModel("Abdillah", "Absen: 2", "kudus",R.drawable.male, "");
        SiswaModel siswa3 = new SiswaModel("Arbitro", "Absen: 3", "kudus",R.drawable.male, "");
        SiswaModel siswa4 = new SiswaModel("Arham", "Absen: 4", "kudus",R.drawable.male, "");
        SiswaModel siswa5 = new SiswaModel("Haqi", "Absen: 5", "kudus",R.drawable.male, "");
        SiswaModel siswa6 = new SiswaModel("Bhishma", "Absen: 6", "jakarta",R.drawable.male, "");
        SiswaModel siswa7 = new SiswaModel("Nesa", "Absen: 7", "kudus",R.drawable.female, "");
        SiswaModel siswa8 = new SiswaModel("Diwa", "Absen: 8", "kudus",R.drawable.male, "");
        SiswaModel siswa9 = new SiswaModel("Devo", "Absen: 9", "kudus",R.drawable.male, "");
        SiswaModel siswa10 = new SiswaModel("Dzaki", "Absen: 10", "kudus",R.drawable.male, "");


        listDataSiswa.add(siswa1);
        listDataSiswa.add(siswa2);
        listDataSiswa.add(siswa3);
        listDataSiswa.add(siswa4);
        listDataSiswa.add(siswa5);
        listDataSiswa.add(siswa6);
        listDataSiswa.add(siswa7);
        listDataSiswa.add(siswa8);
        listDataSiswa.add(siswa9);
        listDataSiswa.add(siswa10);

        adaptorListSiswa adapter = new adaptorListSiswa(listDataSiswa, siswa -> {
            Toast.makeText(this, "hallo " + siswa.getNama(), Toast.LENGTH_SHORT).show();

            Intent in = new Intent(ListSiswa.this, detailInfoSiswa.class);
            in.putExtra("nama", siswa.getNama());
            in.putExtra("detail", siswa.getDetailSiswa());
            startActivity(in);

        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }
}