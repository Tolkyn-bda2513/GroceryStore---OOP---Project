package com.grocery.store;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Grocery Store Management System ===");
        System.out.println("Status: System Running with OOP Principles\n");

        Product p1 = new Product(1, "Milk", 1.5, 50);
        Product p2 = new Product(2, "Apple", 0.5, 100);

        Customer c1 = new Customer(101, "Alice", "Gold", 1200.0);
        Customer c2 = new Customer(); // Используем дефолтный конструктор

        System.out.println("--- Current Inventory ---");
        System.out.println(p1.toString());
        System.out.println(p2.toString());

        System.out.println("\n--- Testing Business Logic ---");

        System.out.println("Is " + p1.getName() + " in stock? " + p1.isInStock());

        p1.restock(10);

        System.out.println("Customer " + c1.getName() + " is VIP: " + c1.isVIP());
        System.out.println("Customer " + c2.getName() + " is VIP: " + c2.isVIP());

        System.out.println("\n--- Final System State ---");
        System.out.println(c1); // Напечатает данные Алисы
        System.out.println("All objects demonstrated successfully.");
    }
}