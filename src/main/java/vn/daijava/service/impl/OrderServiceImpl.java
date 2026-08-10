package vn.daijava.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.daijava.common.OrderStatus;
import vn.daijava.controller.request.CartItemRequest;
import vn.daijava.controller.request.CheckoutRequest;
import vn.daijava.controller.response.OrderDetailResponse;
import vn.daijava.controller.response.OrderResponse;
import vn.daijava.exception.InvalidDataException;
import vn.daijava.exception.ResourceNotFoundException;
import vn.daijava.model.OrderDetailEntity;
import vn.daijava.model.OrderEntity;
import vn.daijava.model.ProductEntity;
import vn.daijava.model.UserEntity;
import vn.daijava.repository.OrderRepository;
import vn.daijava.repository.ProductRepository;
import vn.daijava.repository.UserRepository;
import vn.daijava.service.OrderService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService {

    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
//    private final OrderDetailRepository orderDetailRepository;
    private final UserRepository userRepository;


    @Override
    @Transactional
    public OrderResponse checkout(CheckoutRequest request) {
        String currentUsername = SecurityContextHolder.getContext().getAuthentication().getName();
        log.info("Processing checkout for user: {}", currentUsername);

        UserEntity user = userRepository.findByUsername(currentUsername)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        OrderEntity order = OrderEntity.builder()
                .user(user)
                .shippingAddress(request.getShippingAddress())
                .status(OrderStatus.PEINDING)
                .totalAmount(BigDecimal.ZERO)
                .build();

        BigDecimal totalAmount = BigDecimal.ZERO;
        List<OrderDetailResponse> detailResponses = new ArrayList<>();

        for(CartItemRequest itemReq : request.getItems()) {
            ProductEntity product = productRepository.findById(itemReq.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product Not Found with Id: " + itemReq.getProductId()));

            if(product.getQuantity() < itemReq.getQuantity()) {
                throw new InvalidDataException("Product " + product.getName() + "does not have enough stock. Remaining " + product.getQuantity());
            }

            product.setQuantity(product.getQuantity() - itemReq.getQuantity());
            productRepository.save(product);

            BigDecimal subTotal = product.getPrice().multiply(BigDecimal.valueOf(itemReq.getQuantity()));
            totalAmount = totalAmount.add(subTotal);

            OrderDetailEntity orderDetail = OrderDetailEntity.builder()
                    .product(product)
                    .quantity(itemReq.getQuantity())
                    .unitPrice(product.getPrice())
                    .build();
            order.addOrderDetail(orderDetail);

            detailResponses.add(OrderDetailResponse.builder()
                    .productId(product.getId())
                    .productName(product.getName())
                    .quantity(itemReq.getQuantity())
                    .unitPrice(product.getPrice())
                    .subTotal(subTotal)
                    .build());
        }

        order.setTotalAmount(totalAmount);
        OrderEntity savedOrder = orderRepository.save(order);

        log.info("Checkout successful for user: {}", savedOrder.getId());

        return OrderResponse.builder()
                .orderId(savedOrder.getId())
                .userId(user.getId())
                .shippingAddress(savedOrder.getShippingAddress())
                .totalAmount(savedOrder.getTotalAmount())
                .status(savedOrder.getStatus())
                .details(detailResponses)
                .build();
    }
}
