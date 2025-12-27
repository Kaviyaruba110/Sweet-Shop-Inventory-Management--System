package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Category;
import com.examly.springapp.repository.CategoryRepo;

@Service
public class CategoryServiceImpl implements CategoryService{
    @Autowired
    private CategoryRepo categoryRepo;

    public Category createCategory(Category category)
    {
        Category saved=categoryRepo.save(category);
        return saved;
    }
    public List<Category>getAllCategories()
    {
        List<Category> categories=categoryRepo.findAll();
        
        return categories;
    }
    public Category getCategoryById(Long categoryId)
    {
        return categoryRepo.findById(categoryId).orElseThrow();
    }
    public Category updateCategory(Long categoryId,Category updateCategory)
    {
        Category category=categoryRepo.findById(categoryId).orElseThrow();
        category.setCategoryName(updateCategory.getCategoryName());
        return categoryRepo.save(category);
    }
    public String deleteCategory(Long categoryId)
    {
        categoryRepo.deleteById(categoryId);
        return "Category deleted Successfully";
    }
    public Page<Category>getCategoriesWithPagination(int page,int size)
    {
          PageRequest pageable =PageRequest.of(page, size,Sort.by("categoryId"));
          Page<Category>result=categoryRepo.findAll(pageable);
          return result;
    }
}
