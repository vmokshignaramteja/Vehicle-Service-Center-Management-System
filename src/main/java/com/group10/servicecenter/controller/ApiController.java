package com.group10.servicecenter.controller;

import com.group10.servicecenter.model.*;
import com.group10.servicecenter.service.*;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api")
public class ApiController {
    private final ManagementService service;
    public ApiController(ManagementService service){this.service=service;}
    @GetMapping("/dashboard") public Map<String,Object> dashboard(){return service.dashboard();}
    @GetMapping("/customers") public Collection<Customer> customers(){return service.customers();}
    @PostMapping("/customers") public Customer createCustomer(@RequestBody Map<String,String> r){return service.createCustomer(r);}
    @PutMapping("/customers/{id}") public Customer updateCustomer(@PathVariable String id,@RequestBody Map<String,String> r){return service.updateCustomer(id,r);}
    @DeleteMapping("/customers/{id}") public Map<String,String> deleteCustomer(@PathVariable String id){service.deleteCustomer(id);return Map.of("message","Customer deleted");}
    @GetMapping("/vehicles") public Collection<Vehicle> vehicles(){return service.vehicles();}
    @PostMapping("/vehicles") public Vehicle createVehicle(@RequestBody Map<String,String> r){return service.createVehicle(r);}
    @GetMapping("/vehicles/{id}/history") public List<ServiceJob> history(@PathVariable String id){return service.history(id);}
    @GetMapping("/jobs") public Collection<ServiceJob> jobs(){return service.jobs();}
    @GetMapping("/jobs/{id}") public ServiceJob job(@PathVariable String id){return service.job(id);}
    @PostMapping("/jobs") public ServiceJob createJob(@RequestBody Map<String,String> r){return service.createJob(r);}
    @PatchMapping("/jobs/{id}/status") public ServiceJob updateStatus(@PathVariable String id,@RequestBody Map<String,String> r){return service.updateStatus(id,r.get("status"));}
    @PostMapping("/jobs/{id}/charges") public ServiceJob addCharge(@PathVariable String id,@RequestBody Map<String,Object> r){return service.addCharge(id,r);}
    @PostMapping("/jobs/{id}/invoice") public Invoice createInvoice(@PathVariable String id){return service.createInvoice(id);}
    @GetMapping("/invoices") public Collection<Invoice> invoices(){return service.invoices();}
    @GetMapping("/invoices/{id}") public Invoice invoice(@PathVariable String id){return service.invoice(id);}
}
