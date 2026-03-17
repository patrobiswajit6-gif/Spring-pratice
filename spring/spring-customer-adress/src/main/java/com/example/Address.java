package com.example;

public class Address {

    private String street;
    private String city;

    public void setStreet(String street) {
        this.street = street;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void displayAddress() {
        System.out.println("Street: " + street);
        System.out.println("City: " + city);
    }
}