package com.mentor.springsecurity1.orders.service;


import com.mentor.springsecurity1.orders.dto.request.OrderRequest;
import com.mentor.springsecurity1.orders.dto.request.OrderRequestUpdate;
import com.mentor.springsecurity1.orders.dto.response.OrderResponse;
import com.mentor.springsecurity1.orders.dto.response.OrderResponseDetail;
import com.mentor.springsecurity1.orders.entity.Order;
import com.mentor.springsecurity1.orders.entity.OrderStatus;
import com.mentor.springsecurity1.orders.entity.PaymentStatus;
import com.mentor.springsecurity1.orders.mapper.OrderMapper;
import com.mentor.springsecurity1.orders.repository.OrderRepository;
import com.mentor.springsecurity1.payments.entity.Payment;
import com.mentor.springsecurity1.user.repository.UserRepository;
import jakarta.transaction.SystemException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import org.springframework.data.domain.Pageable;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@RequiredArgsConstructor
@Transactional
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final OrderMapper orderMapper;

    @Override
    @Transactional
    public OrderResponse createOrder(Long userId, OrderRequest request) {
       var user = userRepository.findById(userId).
               orElseThrow(() ->new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
       throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    @Transactional
    public Page<OrderResponse> getOrders(Long userId, OrderStatus orderStatus, Pageable pageable) {
        if (!userRepository.existsById(userId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }
        Page<Order> orders;

        if (orderStatus != null ) {
            orders = orderRepository.findByUserIdAndStatus(userId,orderStatus,pageable);

        }else {
            orders = orderRepository
                    .findByUserId(userId,pageable);
        }
        return orders.map(orderMapper::toResponse);
    }

    @Override
    @Transactional
    public OrderResponse getOrderById(Long orderId) {
        Order order =  orderRepository.findById(orderId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));
        return null;
    }

    @Override
    @Transactional
    public OrderResponse cancelOrder(Long orderId, Long userId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));
        if(!order.getUser().getId().equals(userId)){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "User not allowed to cancel order");
        }
        if(order.getStatus() != OrderStatus.PENDING){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Order has been cancelled");
        }
        order.setStatus(OrderStatus.CANCELLED);
        return null;
    }

    @Override
    @Transactional
    public Page<OrderResponse> getAllOrders(Long userId, Pageable pageable) {
        Page<Order> orders = orderRepository.findAll(pageable);
        return orders.map(orderMapper::toResponse);
    }

    @SneakyThrows
    @Override
    @Transactional
    public Page<OrderResponseDetail> adminList(Long filterUserId, String orderStatus, Pageable pageable) {
        OrderStatus status = orderMapper.mapStringToOrderStatus(orderStatus);

        Page<Order> orders;
        if (filterUserId != null && status != null) {
            orders = orderRepository.findByUserIdAndStatus(filterUserId, status, pageable);
        } else if (filterUserId != null) {
            orders = orderRepository.findByUserId(filterUserId, pageable);
        } else if (status != null) {
            orders = orderRepository.findByStatus(status,pageable);
        } else {
            orders = orderRepository.findAll(pageable);
        }

        return orders.map(orderMapper::mapDetail);
    }

    @Override
    public OrderResponseDetail adminView(Long id)  {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
            return orderMapper.mapDetail(order);
    }

    @Override
    public OrderResponseDetail adminUpdateStatus(Long id, OrderRequestUpdate requestUpdate)  {
        Order order = orderRepository.findById(id)
                .orElseThrow(() ->new ResponseStatusException( HttpStatus.NOT_FOUND,"Order not found with id" + id));

        if (requestUpdate.getOrderStatus() != null && !requestUpdate.getOrderStatus().isBlank()) {
            OrderStatus status = orderMapper.mapStringToOrderStatus(requestUpdate.getOrderStatus());

        }

        if (requestUpdate.getPaymentStatus() !=null && !requestUpdate.getPaymentStatus().isBlank()){
            PaymentStatus newPaymentStatus = orderMapper.mapStringToPaymentStatus(requestUpdate.getPaymentStatus());
            order.setPaymentStatus(newPaymentStatus);
        }
        Order updatedOrder = orderRepository.save(order);
        return orderMapper.mapDetail(updatedOrder);
    }


}
