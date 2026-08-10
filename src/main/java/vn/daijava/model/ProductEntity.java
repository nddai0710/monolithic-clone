package vn.daijava.model;

import jakarta.persistence.*;
import lombok.*;
import vn.daijava.common.UserStatus;

import java.math.BigDecimal;

@Entity
@Table(name = "tbl_products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductEntity extends AbstractEntity<Long> {

    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "price", nullable = false)
    private BigDecimal price;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    @Column(name = "status")
    private UserStatus status; // Có thể dùng Enum tương tự UserStatus

    @Column(name = "image_url")
    private String imageUrl;

    /**
     * @ManyToOne: Nhiều sản phẩm (Many) thuộc về một danh mục (One).
     * fetch = FetchType.LAZY: Kỹ thuật TỐI QUAN TRỌNG giúp tránh lỗi N+1 Query.
     * @JoinColumn: Chỉ định tên cột trong database sẽ là 'category_id'.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private CategoryEntity category;
}