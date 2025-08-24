package com.madesh.ecommerce.Service;

import com.madesh.ecommerce.dto.CategoryResponse;
import com.madesh.ecommerce.model.Category;

import java.util.List;

public interface CategoryService {
    CategoryResponse getAllCategories();
    void createCategory(Category category);
    String deleteCategory(Long categoryId);
    Category updateCategory(Category category, Long categoryId);
}
