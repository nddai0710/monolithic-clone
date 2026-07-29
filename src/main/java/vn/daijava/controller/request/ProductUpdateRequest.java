package vn.daijava.controller.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;
import vn.daijava.common.UserStatus;

import java.math.BigDecimal;

@Getter
@Setter
public class ProductUpdateRequest {

    // Không dùng @NotBlank vì trong API Update (PUT/PATCH),
    // người dùng có thể chỉ muốn cập nhật 1 trường (VD: chỉ đổi giá, không đổi tên)
    private String name;

    private String description;

    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    private BigDecimal price;

    @Min(value = 0, message = "Quantity must be at least 0")
    private Integer quantity;

    // Đổi từ Integer sang UserStatus
    private UserStatus status;
}