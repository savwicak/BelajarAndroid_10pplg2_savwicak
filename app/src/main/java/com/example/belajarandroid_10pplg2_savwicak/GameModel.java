package com.example.belajarandroid_10pplg2_savwicak;

public class GameModel {
    String imgGame;
    String nameGame;
    String releasedGame;
    String detailGame;
    String genreGame;

    public GameModel(String imgGame, String nameGame, String realesedGame, String detailGame, String genreGame) {
        this.imgGame = imgGame;
        this.nameGame = nameGame;
        this.releasedGame = realesedGame;
        this.detailGame = detailGame;
        this.genreGame = genreGame;
    }

    public String getImgGame() {
        return imgGame;
    }

    public String getNameGame() {
        return nameGame;
    }

    public String getRealesedGame() {
        return releasedGame;
    }

    public String getDetailGame() {
        return detailGame;
    }

    public String getGenreGame() {
        return genreGame;
    }
}