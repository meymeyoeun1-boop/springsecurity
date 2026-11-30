package com.mentor.springsecurity1.orders.service;


import com.mentor.springsecurity1.orders.dto.request.OrderRequest;
import com.mentor.springsecurity1.orders.dto.response.OrderResponse;
import com.mentor.springsecurity1.orders.entity.OrderStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.awt.print.Pageable;

public interface OrderService {


    OrderResponse createOrder(Long userId, OrderRequest request);

    Page<OrderResponse> getOrders(Long userId, OrderStatus orderStatus, Pageable pageable);

    OrderResponse getOrderById(Long orderId);

    OrderResponse cancelOrder(Long orderId, Long userId);

    Page<OrderResponse> getAllOrders(Long userId, Pageable pageable);


}
