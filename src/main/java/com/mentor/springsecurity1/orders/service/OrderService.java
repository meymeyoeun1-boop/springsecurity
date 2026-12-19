package com.mentor.springsecurity1.orders.service;


import com.mentor.springsecurity1.orders.dto.request.MetadataRequest;
import com.mentor.springsecurity1.orders.dto.request.OrderRequest;
import com.mentor.springsecurity1.orders.dto.request.OrderRequestUpdate;
import com.mentor.springsecurity1.orders.dto.response.OrderResponse;
import com.mentor.springsecurity1.orders.dto.response.OrderResponseDetail;
import com.mentor.springsecurity1.orders.entity.OrderStatus;
import jakarta.transaction.SystemException;
import org.hibernate.boot.Metadata;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;


import org.springframework.data.domain.Pageable;

import java.util.UUID;

@Service
public interface OrderService {


    OrderResponse createOrder(Long userId, OrderRequest request);

    Page<OrderResponse> getOrders(Long userId, OrderStatus orderStatus, Pageable pageable);

    OrderResponse getOrderById(Long orderId);

    OrderResponse cancelOrder(Long orderId, Long userId);

    Page<OrderResponse> getAllOrders(Long userId, Pageable pageable);

    Page<OrderResponseDetail> adminList(UUID filterUserId, String orderStatus, Pageable pageable);

    OrderResponseDetail adminView(Long id) throws SystemException;

    OrderResponseDetail adminUpdateStatus(Long id , OrderRequestUpdate requestUpdate) throws ChangeSetPersister.NotFoundException;

    Page<OrderResponse>  list(MetadataRequest metadata , Pageable pageable);

    OrderResponse view(Metadata metadata , Long id,Long userId);

    OrderResponse checkout(MetadataRequest metadata , OrderRequest request);




}
