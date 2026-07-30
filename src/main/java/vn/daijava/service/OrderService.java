package vn.daijava.service;

import vn.daijava.controller.request.CheckoutRequest;
import vn.daijava.controller.response.OrderResponse;

public interface OrderService {
    OrderResponse checkout(CheckoutRequest request);
}
