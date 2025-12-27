package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;

@Service
public class ProductServiceImpl implements ProductService
{
    
    @Autowired
    private ProductRepo productRepo;

    public Product addProduct(Product product)
    {
        Product saved=productRepo.save(product);
        return saved;
    }
   
    public List<Product>getAllProducts()
    {
        List<Product>products=productRepo.findAll();
        
        return products;
    }
    
    public Product getProductById(Long id)
    {
        return productRepo.findById(id).orElse(null);
    }
  
    public Product updateProduct(Long id,Product updateProduct)
    {
        Product existing=productRepo.findById(id).orElse(null);
        if(existing==null)
        {
            return null;
        }
            existing.setProductName(updateProduct.getProductName());
            existing.setDescription(updateProduct.getDescription());
        return productRepo.save(existing);
    }
    
    public List<Product>getProductsByCategoryName(String categoryName)
    {
        List<Product>products=productRepo.findByCategory_CategoryName(categoryName);
        
        return products;
    }
    
    public List<Product>getProductByName(String productName)
    {
        List<Product> products=productRepo.findByProductName(productName);
       
        return products;

    }     

}
