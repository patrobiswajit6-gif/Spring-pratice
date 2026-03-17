package com.example;

import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        Customer customer = (Customer) context.getBean("customer");
        Address address = (Address) context.getBean("address");

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Customer ID:");
        customer.setId(sc.nextInt());
        sc.nextLine();

        System.out.println("Enter Customer Name:");
        customer.setName(sc.nextLine());

        System.out.println("Enter Street:");
        address.setStreet(sc.nextLine());

        System.out.println("Enter City:");
        address.setCity(sc.nextLine());

        customer.displayCustomer();
    }
}