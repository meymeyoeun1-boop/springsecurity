package com.mentor.springsecurity1.orders.service;


import com.mentor.springsecurity1.orders.dto.request.MetadataRequest;
import com.mentor.springsecurity1.orders.dto.request.OrderRequest;
import com.mentor.springsecurity1.orders.dto.request.OrderRequestUpdate;
import com.mentor.springsecurity1.orders.dto.response.OrderResponse;
import com.mentor.springsecurity1.orders.dto.response.OrderResponseDetail;
import com.mentor.springsecurity1.orders.entity.Address;
import com.mentor.springsecurity1.orders.entity.Order;
import com.mentor.springsecurity1.orders.entity.OrderStatus;
import com.mentor.springsecurity1.orders.mapper.OrderMapper;
import com.mentor.springsecurity1.orders.repository.AddressRepository;
import com.mentor.springsecurity1.orders.repository.OrderRepository;
import com.mentor.springsecurity1.user.entity.User;
import com.mentor.springsecurity1.user.repository.RoleRepository;
import com.mentor.springsecurity1.user.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.hibernate.boot.Metadata;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import org.springframework.data.domain.Pageable;

import java.util.UUID;

@RequiredArgsConstructor
@Transactional
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final OrderMapper orderMapper;
    private final AddressRepository addressRepository;
    private final RoleRepository roleRepository;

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
        return orders.map(orderMapper::fromOrder);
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
        return orders.map(orderMapper::fromOrder);
    }

    @Override
    public Page<OrderResponseDetail> adminList(UUID filterUserId, String orderStatus, Pageable pageable) {
        return null;
    }

    @SneakyThrows
    @Transactional
    public Page<OrderResponseDetail> adminList(
            Long filterUserId,
            String orderStatus,
            Pageable pageable
    ) {
        OrderStatus status =
                orderMapper.mapStringToOrderStatus(orderStatus);

        Page<Order> orders;

        if (filterUserId != null && status != null) {

            orders = orderRepository.findByUserIdAndStatus(
                    filterUserId, status, pageable
            );

        } else if (filterUserId != null) {

            orders = orderRepository.findByUserId(
                    filterUserId, pageable
            );

        } else if (status != null) {

            orders = orderRepository.findByStatus(
                    status, pageable
            );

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

        if (requestUpdate.getOrderStatus() != null
                && !requestUpdate.getOrderStatus().isBlank()) {

            OrderStatus status = orderMapper.mapStringToOrderStatus(
                    requestUpdate.getOrderStatus()
            );

            order.setStatus(status);
        }
        Order updatedOrder = orderRepository.save(order);
        return orderMapper.mapDetail(updatedOrder);
    }

    @Override
    public Page<OrderResponse> list(MetadataRequest metadata, Pageable pageable) {
        return orderRepository.findByUserId(metadata.getUserId(),pageable)
                .map(orderMapper::fromOrder);
    }



    @Override
    public OrderResponse view(Metadata metadata, Long id,Long userId) {
        Order order = orderRepository.findByIdAndUserId(id,userId)
                .orElseThrow(() -> new RuntimeException("Order not found" + id));
        return orderMapper.fromOrder(order);
    }

   @Transactional
   @Override
    public OrderResponse checkout(MetadataRequest metadata, OrderRequest request) {
        Long userId = metadata.getUserId();
        User user = userRepository.getReferenceById(userId);

        Address address = addressRepository.findByAddressIdAndUserId(request.getAddressId().getAddressId(),userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Address not found"));
        return null;
    }


}
