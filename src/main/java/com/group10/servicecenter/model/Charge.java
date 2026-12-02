package com.group10.servicecenter.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "kind")
@JsonSubTypes({
    @JsonSubTypes.Type(value = PartCharge.class, name = "PART"),
    @JsonSubTypes.Type(value = LabourCharge.class, name = "LABOUR")
})
public abstract class Charge {
    private String id;
    private String description;
    private int quantity;
    private double unitPrice;
    protected Charge() {}
    protected Charge(String id, String description, int quantity, double unitPrice) {
        this.id=id; this.description=description; this.quantity=quantity; this.unitPrice=unitPrice;
    }
    public abstract String getKind();
    public double getTotal(){ return Math.round(quantity * unitPrice * 100.0) / 100.0; }
    public String getId(){return id;} public void setId(String v){id=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public int getQuantity(){return quantity;} public void setQuantity(int v){quantity=v;}
    public double getUnitPrice(){return unitPrice;} public void setUnitPrice(double v){unitPrice=v;}
}
