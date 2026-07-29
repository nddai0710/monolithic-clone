package vn.daijava.service;

import vn.daijava.controller.response.CategoryResponse;
import vn.daijava.controller.request.CategoryCreationRequest;
import vn.daijava.controller.request.CategoryUpdateRequest;

import java.util.List;

public interface CategoryService {
    CategoryResponse createCategory(CategoryCreationRequest request);
    CategoryResponse updateCategory(Long id, CategoryUpdateRequest request);
    CategoryResponse getCategoryById(Long id);
    List<CategoryResponse> getAllCategories();
    void deleteCategoryById(Long id);
}
