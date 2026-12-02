package com.group10.servicecenter.model;

public class PartCharge extends Charge {
    public PartCharge() {}
    public PartCharge(String id, String description, int quantity, double unitPrice) {
        super(id, description, quantity, unitPrice);
    }
    @Override public String getKind(){ return "PART"; }
}
