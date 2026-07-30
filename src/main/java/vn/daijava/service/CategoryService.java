package vn.daijava.service;

import vn.daijava.controller.response.CategoryResponse;
import vn.daijava.controller.request.CategoryCreationRequest;
import vn.daijava.controller.request.CategoryUpdateRequest;
import vn.daijava.controller.response.PageResponse;

public interface CategoryService {
    CategoryResponse createCategory(CategoryCreationRequest request);
    CategoryResponse updateCategory(Long id, CategoryUpdateRequest request);
    CategoryResponse getCategoryById(Long id);
    PageResponse<CategoryResponse> getAllCategorys(int page, int size);
    void deleteCategoryById(Long id);
}
