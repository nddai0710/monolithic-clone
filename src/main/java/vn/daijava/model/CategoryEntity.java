package vn.daijava.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

/**
 * 1. Ý tưởng: Entity đại diện cho bảng danh mục sản phẩm.
 * 2. Kế thừa AbstractEntity: Để tự động có id, createdAt, updatedAt, ... theo chuẩn dự án.
 */
@Entity
@Table(name = "tbl_categories")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoryEntity extends AbstractEntity<Long> {

    @Column(name = "name", nullable = false, unique = true, length = 100)
    private String name;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    /**
     * mappedBy = "category": Báo cho Hibernate biết quan hệ này đã được quản lý
     * bởi thuộc tính 'category' ở bên class ProductEntity.
     * cascade = CascadeType.ALL: (Tuỳ chọn) Nếu xoá Category thì có xoá luôn Product không?
     * Trong E-commerce thực tế hiếm khi xoá hẳn, nên tạm thời ta không dùng Cascade xoá.
     */
    @OneToMany(mappedBy = "category", fetch = FetchType.LAZY)
    private List<ProductEntity> products;
}