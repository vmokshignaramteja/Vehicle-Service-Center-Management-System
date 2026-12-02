package com.group10.servicecenter.model;

public class LabourCharge extends Charge {
    public LabourCharge() {}
    public LabourCharge(String id, String description, int quantity, double unitPrice) {
        super(id, description, quantity, unitPrice);
    }
    @Override public String getKind(){ return "LABOUR"; }
}
