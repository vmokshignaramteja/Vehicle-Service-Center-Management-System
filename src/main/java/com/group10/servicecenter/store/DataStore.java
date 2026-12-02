package com.group10.servicecenter.store;

import com.group10.servicecenter.model.*;
import java.util.*;

public class DataStore {
    public Map<String, Customer> customers = new LinkedHashMap<>();
    public Map<String, Vehicle> vehicles = new LinkedHashMap<>();
    public Map<String, ServiceJob> jobs = new LinkedHashMap<>();
    public Map<String, Invoice> invoices = new LinkedHashMap<>();
}
