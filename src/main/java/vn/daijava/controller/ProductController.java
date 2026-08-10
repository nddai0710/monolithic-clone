package vn.daijava.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import vn.daijava.controller.request.ProductCreationRequest;
import vn.daijava.controller.request.ProductUpdateRequest;
import vn.daijava.controller.response.ApiResponse;
import vn.daijava.controller.response.PageResponse;
import vn.daijava.controller.response.ProductResponse;
import vn.daijava.model.ProductEntity;
import vn.daijava.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping("/{add}")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse createProduct(@Valid @RequestBody ProductCreationRequest request) {
        ProductResponse response = productService.createProduct(request);
        return ApiResponse.builder()
                .status(HttpStatus.CREATED.value())
                .message("Product created successfully")
                .data(response)
                .build();
    }

    @PutMapping("/{id}")
    public ApiResponse updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductUpdateRequest request) {
        ProductResponse response = productService.updateProduct(id, request);
        return ApiResponse.builder()
                .status(HttpStatus.ACCEPTED.value())
                .message("Product updated successfully")
                .data(response)
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse getProductById(@PathVariable Long id) {
        ProductResponse response = productService.getProductById(id);
        return ApiResponse.builder()
                .status(HttpStatus.OK.value())
                .message("Product found")
                .data(response)
                .build();
    }

    @GetMapping
    public ApiResponse getAllProducts(@RequestParam(defaultValue = "0") int page,
                                      @RequestParam(defaultValue = "10") int size) {
        PageResponse<ProductResponse> response = productService.getAllProducts(page, size);
        return ApiResponse.builder()
                .status(HttpStatus.OK.value())
                .message("Products list")
                .data(response)
                .build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse deleteProduct(@PathVariable Long id) {
        // LƯU Ý: Phải có dòng gọi Service này thì DB mới thực sự bị xóa (bên CategoryController của bạn đang bị thiếu)
        productService.deleteProduct(id);

        return ApiResponse.builder()
                .status(HttpStatus.RESET_CONTENT.value())
                .message("Product deleted successfully")
                .build();
    }

    @PostMapping(value = "/{id}/image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadProductImage(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file) {
        try{
            ProductEntity updatedProduct = productService.uploadImage(id, file);
            return ResponseEntity.ok(updatedProduct);
        }catch (Exception e){
            return ResponseEntity.badRequest().body("" + e.getMessage());
        }
    }
}