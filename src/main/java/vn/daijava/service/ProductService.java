package vn.daijava.service;

import vn.daijava.controller.request.ProductCreationRequest;
import vn.daijava.controller.request.ProductUpdateRequest;
import vn.daijava.controller.response.PageResponse;
import vn.daijava.controller.response.ProductResponse;

public interface ProductService {

    // Tạo mới một sản phẩm
    ProductResponse createProduct(ProductCreationRequest request);

    // Cập nhật thông tin sản phẩm theo ID
    ProductResponse updateProduct(Long id, ProductUpdateRequest request);

    // Lấy thông tin chi tiết một sản phẩm
    ProductResponse getProductById(Long id);

    // Lấy danh sách tất cả sản phẩm
    PageResponse<ProductResponse> getAllProducts(int page, int size);

    // Xóa một sản phẩm theo ID
    void deleteProduct(Long id);
}