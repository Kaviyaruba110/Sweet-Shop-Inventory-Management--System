package com.examly.springapp.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.examly.springapp.model.Category;
import com.examly.springapp.service.CategoryService;

@RestController
@RequestMapping("/api/categories")
public class CategoryController 
{
    @Autowired
    private CategoryService categoryService;

    @PostMapping
    public ResponseEntity<Category> createCategory(@RequestBody Category category)
    {
        if(category==null)
        {
            return ResponseEntity.badRequest().build();
        }
        Category saved=categoryService.createCategory(category);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    
    @GetMapping
    public ResponseEntity<List<Category>>getAllCategories()
    {
        List<Category> categories=categoryService.getAllCategories();
        if(categories.isEmpty())
        {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(categories);
    }
    @GetMapping("/{categoryId}")
    public Category getCategoryById(@PathVariable Long categoryId)
    {
        return categoryService.getCategoryById(categoryId);
    }
    
    @PutMapping("/{categoryId}")
    public Category updateCategory(@PathVariable Long categoryId,@RequestBody Category updateCategory)
    {
        Category category=categoryService.updateCategory(categoryId,updateCategory);
        return category;
    }

    @DeleteMapping("/{categoryId}")
    public String deleteCategory(@PathVariable Long categoryId)
    {
        categoryService. deleteCategory(categoryId);
        return "Category deleted Successfully";
    }
    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<Category>>getCategoriesWithPagination(
         @PathVariable int page,
         @PathVariable int size)
    {
          Page<Category>result=categoryService.getCategoriesWithPagination(page,size);
          return ResponseEntity.ok(result);
    }
}
