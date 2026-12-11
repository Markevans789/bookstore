package com.puralsight;

public class Author {
    private int authorID;
    private String firstName;
    private String lastName;
    private String country;

    public Author(int authorID, String firstName, String lastName, String country) {
        this.authorID = authorID;

        this.country = country;

        this.firstName = firstName;

        this.lastName = lastName;
    }

    public String getFullName() {
        return firstName + lastName;
    }
}