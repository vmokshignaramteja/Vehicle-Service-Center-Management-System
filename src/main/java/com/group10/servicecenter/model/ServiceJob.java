package com.group10.servicecenter.model;

import java.util.ArrayList;
import java.util.List;

public class ServiceJob {
    public enum Status { RECEIVED, INSPECTION, IN_PROGRESS, READY, COMPLETED, CANCELLED }
    private String id, vehicleId, customerId, complaint, technician, notes, createdAt, updatedAt, expectedDate;
    private Status status = Status.RECEIVED;
    private List<Charge> charges = new ArrayList<>();
    public ServiceJob() {}
    public String getId(){return id;} public void setId(String v){id=v;}
    public String getVehicleId(){return vehicleId;} public void setVehicleId(String v){vehicleId=v;}
    public String getCustomerId(){return customerId;} public void setCustomerId(String v){customerId=v;}
    public String getComplaint(){return complaint;} public void setComplaint(String v){complaint=v;}
    public String getTechnician(){return technician;} public void setTechnician(String v){technician=v;}
    public String getNotes(){return notes;} public void setNotes(String v){notes=v;}
    public String getCreatedAt(){return createdAt;} public void setCreatedAt(String v){createdAt=v;}
    public String getUpdatedAt(){return updatedAt;} public void setUpdatedAt(String v){updatedAt=v;}
    public String getExpectedDate(){return expectedDate;} public void setExpectedDate(String v){expectedDate=v;}
    public Status getStatus(){return status;} public void setStatus(Status v){status=v;}
    public List<Charge> getCharges(){return charges;} public void setCharges(List<Charge> v){charges=v==null?new ArrayList<>():v;}
    public double getSubtotal(){return Math.round(charges.stream().mapToDouble(Charge::getTotal).sum()*100.0)/100.0;}
}
