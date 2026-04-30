package com.example.belajarandroid_10pplg2_savwicak;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class adaptorListSiswa extends RecyclerView.Adapter<adaptorListSiswa.ViewHolder> {

    private List<SiswaModel> listSiswa;

    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onClick(SiswaModel siswa);
    }

    // constructor
    public adaptorListSiswa(List<SiswaModel> listSiswa, OnItemClickListener listener) {
        this.listSiswa = listSiswa;
        this.listener = listener;
    }

    // ViewHolder
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNama;
        TextView tvAbsen;
        TextView tvAlamat;
        ImageView imgHolder;
        TextView tvDetailSiswa;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNama = itemView.findViewById(R.id.namaSiswa);
            tvAbsen = itemView.findViewById(R.id.absenSiswa);
            tvAlamat = itemView.findViewById(R.id.alamatSiswa);
            imgHolder = itemView.findViewById(R.id.imgSiswa);
            tvDetailSiswa = itemView.findViewById((R.id.detailSiswa));
        }
    }

    @NonNull
    @Override
    public adaptorListSiswa.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adaptor_siswa_layout, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull adaptorListSiswa.ViewHolder holder, int position) {
        SiswaModel nama = listSiswa.get(position);
        holder.tvNama.setText(nama.getNama());

        SiswaModel absen = listSiswa.get(position);
        holder.tvAbsen.setText(absen.getAbsen());

        SiswaModel alamat = listSiswa.get(position);
        holder.tvAlamat.setText(alamat.getAlamat());

        SiswaModel imgholder = listSiswa.get(position);
        holder.imgHolder.setImageResource(imgholder.getImageUser());

        SiswaModel detail = listSiswa.get(position);
        holder.tvDetailSiswa.setText(detail.getDetailSiswa());

        holder.itemView.setOnClickListener(v -> {
            listener.onClick(listSiswa.get(position));
        });

    }

    @Override
    public int getItemCount() {
        return listSiswa.size();
    }
}