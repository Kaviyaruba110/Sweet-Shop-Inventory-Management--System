package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;

@RestController
@RequestMapping("/api/products")
public class ProductController 
{
    @Autowired
    private ProductRepo productRepo;

    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product product)
    {
        Product saved=productRepo.save(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    @GetMapping
    public ResponseEntity<List<Product>>getAllProducts()
    {
        List<Product>products=productRepo.findAll();
        
        return ResponseEntity.ok(products);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id)
    {
        return productRepo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id,@RequestBody Product updateProduct)
    {
        return productRepo.findById(id).map(existing->{
            existing.setProductName(updateProduct.getProductName());
            existing.setDescription(updateProduct.getDescription());
        return ResponseEntity.ok(productRepo.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }
    @GetMapping("/category/{categoryName}")
    public ResponseEntity<List<Product>>getProductsByCategoryName(@PathVariable String categoryName)
    {
        List<Product>products=productRepo.findByCategory_CategoryName(categoryName);
        if(products.isEmpty())
        {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(products);
    }
    @GetMapping("/name/{productName}")
    public ResponseEntity<?>getProductByName(@PathVariable String productName)
    {
        List<Product> products=productRepo.findByProductName(productName);
        if(products.isEmpty())
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No products found with name: "+productName);
        }
        return ResponseEntity.ok(products);

    }  
    

}
