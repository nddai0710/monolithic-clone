package vn.daijava.controller.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.*;
import vn.daijava.common.UserStatus;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonPropertyOrder({"id", "name", "price", "quantity", "categoryId", "categoryName", "description", "status"})
@JsonInclude(JsonInclude.Include.NON_NULL) // Ẩn createdAt, updatedAt nếu chúng bị null
@JsonTypeInfo(use = JsonTypeInfo.Id.CLASS, property = "@class")
public class ProductResponse implements Serializable {

    private static final long serialVersionUID = 1L;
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
