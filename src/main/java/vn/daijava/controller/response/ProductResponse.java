package vn.daijava.controller.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import vn.daijava.common.UserStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@JsonPropertyOrder({"id", "name", "price", "quantity", "categoryId", "categoryName", "description", "status"})
@JsonInclude(JsonInclude.Include.NON_NULL) // Ẩn createdAt, updatedAt nếu chúng bị null
public class ProductResponse {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer quantity;
    private UserStatus status;

    private Long categoryId;
    private String categoryName;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
