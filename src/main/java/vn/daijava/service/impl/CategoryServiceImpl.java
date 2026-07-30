package vn.daijava.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.daijava.controller.response.CategoryResponse;
import vn.daijava.controller.request.CategoryCreationRequest;
import vn.daijava.controller.request.CategoryUpdateRequest;
import vn.daijava.controller.response.PageResponse;
import vn.daijava.controller.response.ProductResponse;
import vn.daijava.exception.InvalidDataException;
import vn.daijava.exception.ResourceNotFoundException;
import vn.daijava.model.CategoryEntity;
import vn.daijava.repository.CategoryRepository;
import vn.daijava.repository.ProductRepository;
import vn.daijava.service.CategoryService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    @Override
    @Transactional
    public CategoryResponse createCategory(CategoryCreationRequest request) {
        log.info("Create new category with name {}", request.getName());

        if(categoryRepository.existsByName(request.getName())) {
            throw new InvalidDataException("Category name already exists");
        }
        CategoryEntity entity = CategoryEntity.builder()
                .name(request.getName())
                .description(request.getDescription())
                .build();

        return mapToResponse(categoryRepository.save(entity));
    }

    @Override
    @Transactional
    public CategoryResponse updateCategory(Long id, CategoryUpdateRequest request) {
        log.info("Updating category with id {}", id);

        CategoryEntity entity = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        if(request.getName() != null && !request.getName().trim().isEmpty() && !request.getName().equals(entity.getName())) {
            if(categoryRepository.existsByName(request.getName())) {
                throw new InvalidDataException("Category name already exists");
            }
            entity.setName(request.getName());
        }

        if(request.getDescription() != null){
            entity.setDescription(request.getDescription());
        }
        return mapToResponse(categoryRepository.save(entity));
    }

    @Override
    public CategoryResponse getCategoryById(Long id) {
        CategoryEntity entity = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id " + id));
        return mapToResponse(entity);
    }

    @Override
    public PageResponse<CategoryResponse> getAllCategorys(int page, int size) {

        log.info("Fetching all categories");
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());

        Page<CategoryEntity> categoryPage = categoryRepository.findAll(pageable);

        List<CategoryResponse> categoryResponse = categoryPage.getContent()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        return PageResponse.<CategoryResponse>builder()
                .currentPage(categoryPage.getNumber())
                .totalPages(categoryPage.getTotalPages())
                .totalElements(categoryPage.getTotalElements())
                .data(categoryResponse)
                .build();
    }

    @Override
    @Transactional
    public void deleteCategoryById(Long id) {
        log.info("Deleting category with id {}", id);

        if(!categoryRepository.existsById(id)) {
            throw new ResourceNotFoundException("Category not found with id " + id);
        }

        if(productRepository.existsById(id)){
            throw new InvalidDataException("Cannot delete category with id " + id);
        }
        categoryRepository.deleteById(id);
    }

    private CategoryResponse mapToResponse(CategoryEntity entity) {
        return CategoryResponse.builder()
                .id((Long) entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .build();
    }
}
