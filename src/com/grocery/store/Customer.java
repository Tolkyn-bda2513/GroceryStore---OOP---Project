package com.grocery.store;

public class Customer {
    private int customerId;
    private String name;
    private String membershipLevel; // Например: "Regular", "Gold"
    private double totalPurchases;

    public Customer(int customerId, String name, String membershipLevel, double totalPurchases) {
        this.customerId = customerId;
        this.name = name;
        this.membershipLevel = membershipLevel;
        this.totalPurchases = totalPurchases;
    }

    public Customer() {
        this.customerId = 100;
        this.name = "Guest";
        this.membershipLevel = "Regular";
        this.totalPurchases = 0.0;
    }

    // Геттеры и сеттеры [cite: 57, 125-131]
    public int getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getMembershipLevel() { return membershipLevel; }
    public double getTotalPurchases() { return totalPurchases; }

    public void setCustomerId(int customerId) { this.customerId = customerId; }
    public void setName(String name) { this.name = name; }
    public void setMembershipLevel(String membershipLevel) { this.membershipLevel = membershipLevel; }
    public void setTotalPurchases(double totalPurchases) { this.totalPurchases = totalPurchases; }

    // Логика [cite: 57, 133-146, 206]
    public boolean isVIP() {
        return totalPurchases > 1000.0 || membershipLevel.equals("Gold");
    }

    public void addPurchase(double amount) {
        if (amount > 0) {
            this.totalPurchases += amount;
        }
    }

    @Override
    public String toString() {
        return "Customer{ID=" + customerId + ", Name='" + name + "', Level='" + membershipLevel + "', Total=" + totalPurchases + "}";
    }
}