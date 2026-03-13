package com.example.ComplainSupportTicket.service;

import com.example.ComplainSupportTicket.model.Category;
import java.util.List;
import java.util.Optional;

public interface CategoryService {
    Category createCategory(Category category);

    List<Category> getAllCategories();

    Optional<Category> getCategoryById(Long id);

    void deleteCategory(Long id);
}
