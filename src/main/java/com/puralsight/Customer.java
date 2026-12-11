package com.puralsight;

public class Customer {
    private int customerId;
    private String firstName;
    private String lastName;
    private String email;
    private String city;
    private String country;

    public Customer(int customerId, String firstName, String lastName,
                    String email, String city, String country) {

        this.customerId = customerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.city = city;
        this.country = country;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }
}
