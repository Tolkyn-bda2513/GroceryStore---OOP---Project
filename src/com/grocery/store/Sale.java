package com.grocery.store;

public class Sale {
    private int saleId;
    private String productName;
    private double totalAmount;
    private String status; // "Pending", "Completed"

    public Sale(int saleId, String productName, double totalAmount, String status) {
        this.saleId = saleId;
        this.productName = productName;
        this.totalAmount = totalAmount;
        this.status = status;
    }

    public Sale() {
        this.saleId = 0;
        this.productName = "Unknown";
        this.totalAmount = 0.0;
        this.status = "Pending";
    }

    // Геттеры и сеттеры [cite: 57]
    public int getSaleId() { return saleId; }
    public String getProductName() { return productName; }
    public double getTotalAmount() { return totalAmount; }
    public String getStatus() { return status; }

    public void setSaleId(int saleId) { this.saleId = saleId; }
    public void setProductName(String productName) { this.productName = productName; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
    public void setStatus(String status) { this.status = status; }

    // Логика [cite: 57, 161-165, 208]
    public void completeSale() {
        this.status = "Completed";
    }

    public void applyTax(double taxRate) {
        this.totalAmount += this.totalAmount * (taxRate / 100);
    }

    @Override
    public String toString() {
        return "Sale{ID=" + saleId + ", Product='" + productName + "', Total=" + totalAmount + ", Status='" + status + "'}";
    }
}