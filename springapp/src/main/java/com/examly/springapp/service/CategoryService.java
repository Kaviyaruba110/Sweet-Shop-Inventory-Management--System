package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.examly.springapp.model.Category;

public interface CategoryService
{
    Category createCategory(Category category);
    
    List<Category>getAllCategories();
    
    Category getCategoryById(Long categoryId);
    
    Category updateCategory(Long categoryId,Category updateCategory);
    
    String deleteCategory(Long categoryId);
    
    Page<Category>getCategoriesWithPagination(int page,int size);
    
} 