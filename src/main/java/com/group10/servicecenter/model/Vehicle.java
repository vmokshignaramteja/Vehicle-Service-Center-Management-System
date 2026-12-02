package com.group10.servicecenter.model;

public class Vehicle {
    private String id, customerId, registration, make, model, year, fuelType, color, createdAt;
    public Vehicle() {}
    public Vehicle(String id, String customerId, String registration, String make, String model,
                   String year, String fuelType, String color, String createdAt) {
        this.id=id; this.customerId=customerId; this.registration=registration; this.make=make;
        this.model=model; this.year=year; this.fuelType=fuelType; this.color=color; this.createdAt=createdAt;
    }
    public String getId(){return id;} public void setId(String v){id=v;}
    public String getCustomerId(){return customerId;} public void setCustomerId(String v){customerId=v;}
    public String getRegistration(){return registration;} public void setRegistration(String v){registration=v;}
    public String getMake(){return make;} public void setMake(String v){make=v;}
    public String getModel(){return model;} public void setModel(String v){model=v;}
    public String getYear(){return year;} public void setYear(String v){year=v;}
    public String getFuelType(){return fuelType;} public void setFuelType(String v){fuelType=v;}
    public String getColor(){return color;} public void setColor(String v){color=v;}
    public String getCreatedAt(){return createdAt;} public void setCreatedAt(String v){createdAt=v;}
    public String getDisplayName(){return make + " " + model;}
}
