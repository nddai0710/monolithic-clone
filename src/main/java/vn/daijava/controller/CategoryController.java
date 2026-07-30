package vn.daijava.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import vn.daijava.controller.response.ApiResponse;
import vn.daijava.controller.response.CategoryResponse;
import vn.daijava.controller.request.CategoryCreationRequest;
import vn.daijava.controller.request.CategoryUpdateRequest;
import vn.daijava.controller.response.PageResponse;
import vn.daijava.controller.response.ProductResponse;
import vn.daijava.service.CategoryService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping("/{add}")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse createCategory(@Valid @RequestBody CategoryCreationRequest request){
        CategoryResponse response = categoryService.createCategory(request);
        return ApiResponse.builder()
                .status(HttpStatus.CREATED.value())
                .message("Category created successfully")
                .data(response)
                .build();
    }

    @PutMapping("/{id}")
    public ApiResponse updateCategory(@PathVariable Long id,
                                      @Valid @RequestBody CategoryUpdateRequest request){
        CategoryResponse response = categoryService.updateCategory(id, request);
        return ApiResponse.builder()
                .status(HttpStatus.ACCEPTED.value())
                .message("Category updated successfully")
                .data(response)
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse getCategoryById(@PathVariable Long id){
        CategoryResponse response = categoryService.getCategoryById(id);
        return ApiResponse.builder()
                .status(HttpStatus.OK.value())
                .message("Category found")
                .data(response)
                .build();
    }

    @GetMapping
    public ApiResponse getAllCategorys(@RequestParam(defaultValue = "0") int page,
                                      @RequestParam(defaultValue = "10") int size) {
        PageResponse<CategoryResponse> response = categoryService.getAllCategorys(page, size);
        return ApiResponse.builder()
                .status(HttpStatus.OK.value())
                .message("Categorys list")
                .data(response)
                .build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse deleteCategoryById(@PathVariable Long id) {
        categoryService.deleteCategoryById(id);
        return ApiResponse.builder()
                .status(HttpStatus.RESET_CONTENT.value())
                .message("Category deleted successfully")
                .build();
    }
}
