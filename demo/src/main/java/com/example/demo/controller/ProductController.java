package com.example.demo.controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.demo.entity.Product;
import com.example.demo.service.ProductService;
@RestController
@RequestMapping("/api/products")
@CrossOrigin("http://localhost:3001")
public class ProductController {
 private final ProductService service;
 public ProductController(ProductService service) {
 this.service = service;
 }
 @PostMapping
 public Product create(@RequestBody Product product) {
 return service.save(product);
 }
 @GetMapping
 public List<Product> getAll() {
 return service.getAll();
 }
}