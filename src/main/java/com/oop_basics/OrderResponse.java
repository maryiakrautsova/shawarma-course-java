package com.oop_basics;

public class OrderResponse {
    private Integer id;
    private String status;
    private double price;
    private int receiptId;

    public OrderResponse(Integer id, String status, double price, int receiptId) {
        this.id = id;
        this.status = status;
        this.price = price;
        this.receiptId = receiptId;
    }

    public OrderResponse() {
        this.id = 0;
        this.status = "NEW";
        this.price = 100;
        this.receiptId = 1;
    }

    public void summary() {
        System.out.println(status + id + price + receiptId);
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getReceiptId() {
        return receiptId;
    }

    public void setReceiptId(int receiptId) {
        this.receiptId = receiptId;
    }

    public void addDiscount (int percent) {
        boolean isValid = validateDiscount(percent);
        if (!isValid) {
            System.out.println("Скидка не применилась: " + percent);
            return;
        }

        this.price = this.price + percent;
    }

    private boolean validateDiscount(int percent) {
        if (percent < 0) {
            return false;
        }
        if (percent > 100) {
            return false;
        }
        return true;
    }
}
