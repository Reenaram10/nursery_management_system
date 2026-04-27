package com.nursery.management.controller;

import com.nursery.management.model.Customer;
import com.nursery.management.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    @Autowired
    private CustomerService customerService;

    @GetMapping
    public List<Customer> getAll() {
        return customerService.getAllCustomers();
    }

    @PostMapping
    public Customer save(@RequestBody Customer customer) {
        return customerService.saveCustomer(customer);
    }
}
