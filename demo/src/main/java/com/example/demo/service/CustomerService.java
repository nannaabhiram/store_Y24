package com.example.demo.service;
import java.util.List;
import org.springframework.stereotype.Service;
import com.example.demo.entity.Customer;
import com.example.demo.repository.CustomerRepository;
@Service
public class CustomerService {
 private final CustomerRepository repo;
 public CustomerService(CustomerRepository repo) {
 this.repo = repo;
 }
 public Customer save(Customer customer) {
 return repo.save(customer);
 }
 public List<Customer> getAll() {
 return repo.findAll();
 }
}