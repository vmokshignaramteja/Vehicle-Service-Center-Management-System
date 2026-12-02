package com.group10.servicecenter.model;

public class Customer extends Person {
    private String id;
    private String address;
    private String createdAt;

    public Customer() {}
    public Customer(String id, String name, String phone, String email, String address, String createdAt) {
        super(name, phone, email);
        this.id = id; this.address = address; this.createdAt = createdAt;
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
}
