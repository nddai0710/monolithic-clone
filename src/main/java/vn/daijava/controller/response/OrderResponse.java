package vn.daijava.controller.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import vn.daijava.common.OrderStatus;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@Builder
public class OrderResponse {
    private Long orderId;
    private Long userId;
    private String shippingAddress;
    private BigDecimal totalAmount;
    private OrderStatus status;
    private List<OrderDetailResponse> details;
}
