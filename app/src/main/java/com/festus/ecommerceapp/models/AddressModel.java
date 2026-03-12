package com.festus.ecommerceapp.models;

public class AddressModel {
    private int id;
    private String name;
    private String address;
    private String city;
    private String postalCode;
    private String phoneNumber;
    private String fullAddress;
    private boolean isSelect;
    public AddressModel() {

    }
    public AddressModel(int id, String name, String address, String city,
                        String postalCode, String phoneNumber, String fullAddress) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.city = city;
        this.postalCode = postalCode;
        this.phoneNumber = phoneNumber;
        this.fullAddress = fullAddress;
        this.isSelect = false; // default not selected
    }
    public AddressModel(String name, String address, String city,
                        String postalCode, String phoneNumber, String fullAddress) {
        this.name = name;
        this.address = address;
        this.city = city;
        this.postalCode = postalCode;
        this.phoneNumber = phoneNumber;
        this.fullAddress = fullAddress;
        this.isSelect = false;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getPostalCode() { return postalCode; }
    public void setPostalCode(String postalCode) { this.postalCode = postalCode; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getFullAddress() { return fullAddress; }
    public void setFullAddress(String fullAddress) { this.fullAddress = fullAddress; }

    public boolean isSelect() { return isSelect; }
    public void setSelect(boolean selected) { this.isSelect = selected; }
}