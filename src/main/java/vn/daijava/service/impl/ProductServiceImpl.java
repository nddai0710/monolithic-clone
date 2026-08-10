package vn.daijava.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import vn.daijava.controller.request.ProductCreationRequest;
import vn.daijava.controller.request.ProductUpdateRequest;
import vn.daijava.controller.response.PageResponse;
import vn.daijava.controller.response.ProductResponse;
import vn.daijava.exception.InvalidDataException;
import vn.daijava.exception.ResourceNotFoundException;
import vn.daijava.model.ProductEntity;
import vn.daijava.model.CategoryEntity;
import vn.daijava.common.UserStatus;
import vn.daijava.repository.CategoryRepository;
import vn.daijava.repository.ProductRepository;
import vn.daijava.service.FileUploadService;
import vn.daijava.service.ProductService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final FileUploadService fileUploadService;

    @Override
    @Transactional
    @CacheEvict(value = "products_page", allEntries = true)
    public ProductResponse createProduct(ProductCreationRequest request) {
        log.info("Creating new product with name: {}", request.getName());

        if (productRepository.existsByName(request.getName())) {
            throw new InvalidDataException("Product name already exists");
        }

        CategoryEntity category = categoryRepository.findById(request.getCategoryId().longValue())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + request.getCategoryId()));

        ProductEntity entity = ProductEntity.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .quantity(request.getQuantity())
                .status(UserStatus.ACTIVE) // Đổi số 1 thành Enum chuẩn
                .category(category) // Gắn Category vào Product
                .build();

        ProductEntity savedEntity = productRepository.save(entity);
        return mapToResponse(savedEntity);
    }

    @Override
    @Transactional
    @Caching(evict = {
            @CacheEvict(value = "product_detail", key = "#id"),
            @CacheEvict(value = "products_page", allEntries = true)
    })
    public ProductResponse updateProduct(Long id, ProductUpdateRequest request) {
        log.info("Updating product with id: {}", id);

        ProductEntity entity = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));

        if (request.getName() != null && !request.getName().equals(entity.getName())) {
            if (productRepository.existsByName(request.getName())) {
                throw new InvalidDataException("Product name already exists");
            }
            entity.setName(request.getName());
        }

        if (request.getDescription() != null) entity.setDescription(request.getDescription());
        if (request.getPrice() != null) entity.setPrice(request.getPrice());
        if (request.getQuantity() != null) entity.setQuantity(request.getQuantity());
        if (request.getStatus() != null) entity.setStatus(request.getStatus());

        return mapToResponse(productRepository.save(entity));
    }

    @Override
    @Cacheable(value = "product_detail", key = "#id")
    public ProductResponse getProductById(Long id) {
        log.info("Fetching product detail from DB for ID: {}", id);
        ProductEntity entity = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        return mapToResponse(entity);
    }

    @Override
    @Cacheable(value = "products_page", key = "#page + '-' + #size")
    public PageResponse<ProductResponse> getAllProducts(int page, int size) {
        log.info("Fetching products page: {}, size: {}", page, size);

        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());

        Page<ProductEntity> productPage = productRepository.findAll(pageable);

        List<ProductResponse> productResponses = productPage.getContent()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        return PageResponse.<ProductResponse>builder()
                .currentPage(productPage.getNumber())
                .totalPages(productPage.getTotalPages())
                .totalElements(productPage.getTotalElements())
                .data(productResponses)
                .build();
    }

    @Override
    @Transactional
    @Caching(evict = {
            @CacheEvict(value = "product_detail", key = "#id"),
            @CacheEvict(value = "products_page", allEntries = true)
    })
    public void deleteProduct(Long id) {
        log.info("Deleting product with id: {}", id);
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found with id: " + id);
        }
        productRepository.deleteById(id);
    }

    @Override
    public ProductEntity uploadImage(Long productId, MultipartFile file) throws Exception {
        ProductEntity product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + productId));

        String imageUrl = fileUploadService.uploadFile(file);

        product.setImageUrl(imageUrl);

        return productRepository.save(product);
    }

    // Tái sử dụng việc mapping nội bộ, nếu dự án có dùng MapStruct thì có thể thay thế
    private ProductResponse mapToResponse(ProductEntity entity) {
        return ProductResponse.builder()
                .id((Long) entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .price(entity.getPrice())
                .quantity(entity.getQuantity())
                .status(entity.getStatus())
                .categoryId(entity.getCategory() != null ? (Long) entity.getCategory().getId() : null)
                .categoryName(entity.getCategory() != null ? entity.getCategory().getName() : null)
                //.createdAt(entity.getCreatedAt()) // Mở comment nếu AbstractEntity có field này
                //.updatedAt(entity.getUpdatedAt()) // Mở comment nếu AbstractEntity có field này
                .build();
    }
}