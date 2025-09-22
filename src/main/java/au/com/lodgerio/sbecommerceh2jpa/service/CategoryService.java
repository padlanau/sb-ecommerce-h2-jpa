package au.com.lodgerio.sbecommerceh2jpa.service;

import au.com.lodgerio.sbecommerceh2jpa.model.Category;
import au.com.lodgerio.sbecommerceh2jpa.payload.CategoryDTO;
import au.com.lodgerio.sbecommerceh2jpa.payload.CategoryResponse;

import java.util.List;

public interface CategoryService {
/*
    List<Category> getAllCategories();
    void addCategory(Category category);

    String deleteCategory(Long category);
    String deleteCategoryBetterVersion(Long category);

    Category updateCategory(Category category, Long categoryId);
    Category updateCategoryBetterVersion(Category category, Long categoryId);

    was changed to DTO below
   */

    CategoryResponse getAllCategories(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);
    CategoryDTO createCategory(CategoryDTO categoryDTO);
    CategoryDTO deleteCategory(Long categoryId);
    CategoryDTO updateCategory(CategoryDTO categoryDTO, Long categoryId);
}