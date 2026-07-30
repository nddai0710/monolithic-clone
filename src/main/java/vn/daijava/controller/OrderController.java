package vn.daijava.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import vn.daijava.controller.request.CheckoutRequest;
import vn.daijava.controller.response.ApiResponse;
import vn.daijava.controller.response.OrderResponse;
import vn.daijava.service.OrderService;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/checkout")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse checkout(@Valid @RequestBody CheckoutRequest request) {
        OrderResponse response = orderService.checkout(request);
        return ApiResponse.builder()
                .status(HttpStatus.CREATED.value())
                .message("Order placed successfully")
                .data(response)
                .build();
    }
}
