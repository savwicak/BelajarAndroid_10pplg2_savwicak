package com.example.belajarandroid_10pplg2_savwicak;

public class SiswaModel {
    String nama;
    String absen;
    String alamat;
    int imageUser;
    String detailSiswa;


    public SiswaModel(String nama, String absen, String alamat, int imageUser, String detailSiswa) {
        this.nama = nama;
        this.absen = absen;
        this.alamat = alamat;
        this.imageUser = imageUser;
        this.detailSiswa = detailSiswa;
    }
    public String getDetailSiswa(){
        return detailSiswa;
    }

    public String getNama() {
        return nama;
    }

    public String getAbsen() {
        return absen;
    }

    public String getAlamat() {
        return alamat;
    }

    public int getImageUser() {
        return imageUser;
    }
}
