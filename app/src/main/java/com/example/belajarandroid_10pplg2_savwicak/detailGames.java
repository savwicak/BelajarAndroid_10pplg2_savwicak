package com.example.belajarandroid_10pplg2_savwicak;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;

public class detailGames extends AppCompatActivity {

    ImageView imgGame;
    TextView tvName, tvRelease, tvDetail, tvGenre;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_games);

        imgGame = findViewById(R.id.imgDetailGame);
        tvName = findViewById(R.id.tvDetailGameName);
        tvRelease = findViewById(R.id.tvDetailRelease);
        tvDetail = findViewById(R.id.tvGameDescription);
        tvGenre = findViewById(R.id.tvGenre);

        Intent in = getIntent();

        tvName.setText(in.getStringExtra("name"));
        tvRelease.setText(in.getStringExtra("release"));
        tvDetail.setText(in.getStringExtra("detail"));
        tvGenre.setText(in.getStringExtra("genre"));

        Glide.with(this)
                .load(in.getStringExtra("image"))
                .into(imgGame);
    }
}