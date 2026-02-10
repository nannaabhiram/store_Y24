package com.example.demo.controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.demo.entity.Customer;
import com.example.demo.service.CustomerService;
@RestController
@RequestMapping("/api/customers")
@CrossOrigin("http://localhost:3001")
public class CustomerController {
 private final CustomerService service;
 public CustomerController(CustomerService service) {
 this.service = service;
 }
 @PostMapping
 public Customer create(@RequestBody Customer customer) {
 return service.save(customer);
 }
 @GetMapping
 public List<Customer> getAll() {
 return service.getAll();
 }
}