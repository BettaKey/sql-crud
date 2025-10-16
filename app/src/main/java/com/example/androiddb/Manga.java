package com.example.androiddb;

public class Manga {
    private int ID_Manga;
    private String manga_Name;
    private String manga_Author;

    public Manga(int ID_Manga, String manga_Name, String manga_Author) {
        this.ID_Manga = ID_Manga;
        this.manga_Name = manga_Name;
        this.manga_Author = manga_Author;
    }

    public int getID_Manga() {
        return ID_Manga;
    }

    public String getManga_Name() {
        return manga_Name;
    }

    public String getManga_Author() {
        return manga_Author;
    }

}
