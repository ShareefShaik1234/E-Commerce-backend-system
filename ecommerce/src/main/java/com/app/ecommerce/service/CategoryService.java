package com.app.ecommerce.service;

import com.app.ecommerce.entity.Category;
import com.app.ecommerce.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    // Add Category
    public Category addCategory(Category category) {

        Category existing = categoryRepository.findByName(category.getName());

        if (existing != null) {
            throw new RuntimeException("Category already exists");
        }

        return categoryRepository.save(category);
    }

    // Get All Categories
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    // Update Category
    public Category updateCategory(Long id, Category category) {

        Category existing = categoryRepository.findById(id).orElse(null);

        if (existing != null) {
            existing.setName(category.getName());
            return categoryRepository.save(existing);
        }

        return null;
    }

    // Delete Category
    public String deleteCategory(Long id) {

        categoryRepository.deleteById(id);

        return "Category Deleted Successfully";
    }
}