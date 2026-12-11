package com.puralsight;

public class Books {
    private int bookID;
    private String title;
    private int authorID;
    private int genreID;
    private double price;
    private Object publicationYear;
    private Object stockQuantity;

    public class Book {
        private int bookID;
        private String title;
        private int authorID;
        private int genreID;
        private double price;
        private int publicationyear;
        private int stockquantity;

    }

    public void Book(int bookID, String title, int authorID, int genreID, double price, int publicationyear, int stockquantity) {

        this.bookID = bookID;
        this.title = title;
        this.authorID = authorID;
        this.genreID = genreID;
        this.price = price;
        this.publicationYear = publicationYear;
        this.stockQuantity = stockQuantity;
    }

    public String getTitle() {
        return title;
    }

    public double getPrice() {
        return price;
    }


}
