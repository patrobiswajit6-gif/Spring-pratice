package com.example;

public class Customer {

    private int id;
    private String name;
    private Address address;

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Address getAddress() {
        return address;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public void displayCustomer() {

        System.out.println("Customer ID: " + id);
        System.out.println("Customer Name: " + name);

        address.displayAddress();
    }

}