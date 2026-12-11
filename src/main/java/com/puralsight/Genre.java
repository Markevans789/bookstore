package com.puralsight;

public class Genre {
    private int genreID;
    private String name;

    public Genre(int genreID, String name) {
        this.genreID = genreID;
        this.name = name;
    }

    public int getGenreId() {
        return genreID;
    }

    public String getName() {
        return name;
    }
}
