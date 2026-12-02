package com.group10.servicecenter.model;

public class Invoice {
    private String id, jobId, customerId, vehicleId, invoiceNumber, issuedAt;
    private double subtotal, taxRate, taxAmount, total;
    public Invoice() {}
    public Invoice(String id, String jobId, String customerId, String vehicleId, String invoiceNumber,
                   String issuedAt, double subtotal, double taxRate, double taxAmount, double total) {
        this.id=id; this.jobId=jobId; this.customerId=customerId; this.vehicleId=vehicleId;
        this.invoiceNumber=invoiceNumber; this.issuedAt=issuedAt; this.subtotal=subtotal;
        this.taxRate=taxRate; this.taxAmount=taxAmount; this.total=total;
    }
    public String getId(){return id;} public void setId(String v){id=v;}
    public String getJobId(){return jobId;} public void setJobId(String v){jobId=v;}
    public String getCustomerId(){return customerId;} public void setCustomerId(String v){customerId=v;}
    public String getVehicleId(){return vehicleId;} public void setVehicleId(String v){vehicleId=v;}
    public String getInvoiceNumber(){return invoiceNumber;} public void setInvoiceNumber(String v){invoiceNumber=v;}
    public String getIssuedAt(){return issuedAt;} public void setIssuedAt(String v){issuedAt=v;}
    public double getSubtotal(){return subtotal;} public void setSubtotal(double v){subtotal=v;}
    public double getTaxRate(){return taxRate;} public void setTaxRate(double v){taxRate=v;}
    public double getTaxAmount(){return taxAmount;} public void setTaxAmount(double v){taxAmount=v;}
    public double getTotal(){return total;} public void setTotal(double v){total=v;}
}
