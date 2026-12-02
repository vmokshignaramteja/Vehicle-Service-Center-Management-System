package com.group10.servicecenter.service;

import com.group10.servicecenter.model.*;
import com.group10.servicecenter.store.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
public class ManagementService {
    private final JsonFileStore store;
    private static final DateTimeFormatter STAMP = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
    public ManagementService(JsonFileStore store){this.store=store;}
    private String id(){return UUID.randomUUID().toString();}
    private String now(){return LocalDateTime.now().format(STAMP);}
    private void required(String value, String label){
        if(value==null || value.isBlank()) throw new DomainException(label+" is required", HttpStatus.BAD_REQUEST);
    }
    public synchronized Collection<Customer> customers(){return store.get().customers.values();}
    public synchronized Customer createCustomer(Map<String,String> r){
        required(r.get("name"),"Name"); required(r.get("phone"),"Phone");
        Customer c=new Customer(id(),r.get("name").trim(),r.get("phone").trim(),r.get("email"),r.get("address"),now());
        store.get().customers.put(c.getId(),c); store.save(); return c;
    }
    public synchronized Customer updateCustomer(String id, Map<String,String> r){
        Customer c=store.get().customers.get(id); if(c==null) throw missing("Customer");
        required(r.get("name"),"Name"); required(r.get("phone"),"Phone");
        c.setName(r.get("name").trim()); c.setPhone(r.get("phone").trim()); c.setEmail(r.get("email")); c.setAddress(r.get("address"));
        store.save(); return c;
    }
    public synchronized void deleteCustomer(String id){
        if(store.get().vehicles.values().stream().anyMatch(v->v.getCustomerId().equals(id))) throw new DomainException("Remove or reassign this customer's vehicles first.",HttpStatus.CONFLICT);
        if(store.get().customers.remove(id)==null) throw missing("Customer"); store.save();
    }
    public synchronized Collection<Vehicle> vehicles(){return store.get().vehicles.values();}
    public synchronized Vehicle createVehicle(Map<String,String> r){
        required(r.get("customerId"),"Customer"); required(r.get("registration"),"Registration"); required(r.get("make"),"Make"); required(r.get("model"),"Model");
        if(!store.get().customers.containsKey(r.get("customerId"))) throw missing("Customer");
        boolean duplicate=store.get().vehicles.values().stream().anyMatch(v->v.getRegistration().equalsIgnoreCase(r.get("registration").trim()));
        if(duplicate) throw new DomainException("A vehicle with this registration already exists.",HttpStatus.CONFLICT);
        Vehicle v=new Vehicle(id(),r.get("customerId"),r.get("registration").trim().toUpperCase(),r.get("make").trim(),r.get("model").trim(),r.get("year"),r.get("fuelType"),r.get("color"),now());
        store.get().vehicles.put(v.getId(),v); store.save(); return v;
    }
    public synchronized Collection<ServiceJob> jobs(){return store.get().jobs.values();}
    public synchronized ServiceJob job(String id){ServiceJob j=store.get().jobs.get(id); if(j==null)throw missing("Service job"); return j;}
    public synchronized ServiceJob createJob(Map<String,String> r){
        required(r.get("vehicleId"),"Vehicle"); required(r.get("complaint"),"Customer complaint");
        Vehicle v=store.get().vehicles.get(r.get("vehicleId")); if(v==null)throw missing("Vehicle");
        ServiceJob j=new ServiceJob(); j.setId(id()); j.setVehicleId(v.getId()); j.setCustomerId(v.getCustomerId());
        j.setComplaint(r.get("complaint").trim()); j.setTechnician(r.get("technician")); j.setExpectedDate(r.get("expectedDate"));
        j.setNotes(r.get("notes")); j.setStatus(ServiceJob.Status.RECEIVED); j.setCreatedAt(now()); j.setUpdatedAt(now());
        store.get().jobs.put(j.getId(),j); store.save(); return j;
    }
    public synchronized ServiceJob updateStatus(String id, String status){
        ServiceJob j=job(id);
        try { j.setStatus(ServiceJob.Status.valueOf(status.toUpperCase())); }
        catch(Exception e){throw new DomainException("Invalid service status.",HttpStatus.BAD_REQUEST);}
        j.setUpdatedAt(now()); store.save(); return j;
    }
    public synchronized ServiceJob addCharge(String id, Map<String,Object> r){
        ServiceJob j=job(id); String kind=String.valueOf(r.getOrDefault("kind","")).toUpperCase();
        String desc=String.valueOf(r.getOrDefault("description","")).trim();
        int qty; double price;
        try {qty=Integer.parseInt(String.valueOf(r.getOrDefault("quantity","1"))); price=Double.parseDouble(String.valueOf(r.getOrDefault("unitPrice","0")));}
        catch(Exception e){throw new DomainException("Quantity and unit price must be valid numbers.",HttpStatus.BAD_REQUEST);}
        if(desc.isBlank()||qty<1||price<0||!Double.isFinite(price)) throw new DomainException("Enter a description, quantity of at least 1 and a non-negative price.",HttpStatus.BAD_REQUEST);
        Charge charge;
        if(kind.equals("PART")) charge=new PartCharge(id(),desc,qty,price);
        else if(kind.equals("LABOUR")) charge=new LabourCharge(id(),desc,qty,price);
        else throw new DomainException("Charge type must be PART or LABOUR.",HttpStatus.BAD_REQUEST);
        j.getCharges().add(charge); j.setUpdatedAt(now()); store.save(); return j;
    }
    public synchronized Invoice createInvoice(String jobId){
        ServiceJob j=job(jobId);
        Optional<Invoice> existing=store.get().invoices.values().stream().filter(i->i.getJobId().equals(jobId)).findFirst();
        if(existing.isPresent()) return existing.get();
        if(j.getCharges().isEmpty()) throw new DomainException("Add at least one part or labour charge before invoicing.",HttpStatus.CONFLICT);
        double subtotal=j.getSubtotal(), rate=0.18, tax=Math.round(subtotal*rate*100.0)/100.0;
        String invoiceId=id(), number="VSC-"+LocalDate.now().getYear()+"-"+invoiceId.substring(0,8).toUpperCase();
        Invoice invoice=new Invoice(invoiceId,jobId,j.getCustomerId(),j.getVehicleId(),number,now(),subtotal,rate,tax,Math.round((subtotal+tax)*100.0)/100.0);
        store.get().invoices.put(invoiceId,invoice); store.save(); return invoice;
    }
    public synchronized Collection<Invoice> invoices(){return store.get().invoices.values();}
    public synchronized Invoice invoice(String id){Invoice i=store.get().invoices.get(id); if(i==null)throw missing("Invoice"); return i;}
    public synchronized List<ServiceJob> history(String vehicleId){
        if(!store.get().vehicles.containsKey(vehicleId))throw missing("Vehicle");
        return store.get().jobs.values().stream().filter(j->j.getVehicleId().equals(vehicleId))
            .sorted(Comparator.comparing(ServiceJob::getCreatedAt).reversed()).toList();
    }
    public synchronized Map<String,Object> dashboard(){
        Collection<ServiceJob> jobs=store.get().jobs.values();
        long active=jobs.stream().filter(j->!List.of(ServiceJob.Status.COMPLETED,ServiceJob.Status.CANCELLED).contains(j.getStatus())).count();
        double billed=store.get().invoices.values().stream().mapToDouble(Invoice::getTotal).sum();
        Map<String,Object> out=new LinkedHashMap<>();
        out.put("customers",store.get().customers.size()); out.put("vehicles",store.get().vehicles.size());
        out.put("activeJobs",active); out.put("totalJobs",jobs.size()); out.put("invoices",store.get().invoices.size());
        out.put("billed",Math.round(billed*100.0)/100.0);
        out.put("recentJobs",jobs.stream().sorted(Comparator.comparing(ServiceJob::getCreatedAt).reversed()).limit(6).toList());
        return out;
    }
    private DomainException missing(String what){return new DomainException(what+" not found.",HttpStatus.NOT_FOUND);}
}
