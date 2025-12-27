package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Category;
import com.examly.springapp.repository.CategoryRepo;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepo categoryRepo;

    // Add Category
    public Category addCategory(Category category) {
        return categoryRepo.save(category);
    }

    // Get All Categories
    public List<Category> getAllCategories() {
        return categoryRepo.findAll();
    }

    // Get Category By Id
    public Optional<Category> getCategoryById(int id) {
        return categoryRepo.findById(id);
    }
}
