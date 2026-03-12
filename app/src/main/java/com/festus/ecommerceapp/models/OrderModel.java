package com.festus.ecommerceapp.models;

public class OrderModel {
    private int id;
    private String userId;
    private String address;
    private String phone;
    private double totalAmount;
    private String date;
    private String status;
    public OrderModel(int id, String userId, String address, String phone,
                      double totalAmount, String date, String status) {
        this.id = id;
        this.userId = userId;
        this.address = address;
        this.phone = phone;
        this.totalAmount = totalAmount;
        this.date = date;
        this.status = status;
    }
    public int getId() { return id; }
    public String getUserId() { return userId; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
    public double getTotalAmount() { return totalAmount; }
    public String getDate() { return date; }
    public String getStatus() { return status; }
}