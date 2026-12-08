package com.mentor.springsecurity1.orders.mapper;

import com.mentor.springsecurity1.orders.dto.response.OrderItemResponse;
import com.mentor.springsecurity1.orders.dto.response.OrderResponse;
import com.mentor.springsecurity1.orders.dto.response.OrderResponseDetail;
import com.mentor.springsecurity1.orders.entity.Order;
import com.mentor.springsecurity1.orders.entity.OrderItem;
import com.mentor.springsecurity1.orders.entity.OrderStatus;
import com.mentor.springsecurity1.orders.entity.PaymentStatus;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;


@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(source = "orderNumber", target = "orderNumber")
    @Mapping(target = "note", source = "note")
    @Mapping(target = "items", source = "items")
    @Mapping(target = "paymentMethod", source = "payment.method")
    @Mapping(target = "paymentStatus", source = "payment.status")
    OrderResponse toResponse(Order order);

    @Mapping(target = "productId", source = "product.id")
    @Mapping(target = "productName", source = "product.name")
    @Mapping(target = "productImage", ignore = true)
    OrderItemResponse fromOrderItem(OrderItem orderItem);

    @Mapping(target = "userId",source = "user.id")
    @Mapping(target = "shippingFee", source = "shippingFee")
    @Mapping(target = "userName", source = "user.email")
    @Mapping(target = "totalAmount", source = "totalAmount")
    @Mapping(target = "subtotal", source = "subtotal")
    @Mapping(target = "discountAmount", source = "discountAmount")
    @Mapping(target = "status", source = "status", qualifiedByName = "orderStatusToString")
    OrderResponseDetail mapDetail(Order order);

    @Named("stringToOrderStatus")
    default OrderStatus mapStringToOrderStatus(String status) {
        if (status == null || status.isBlank()) {
            return null;
        }
        try {
            return OrderStatus.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid Order Status: " + status);
        }
    }

    @Named("orderStatusToString")
    default String mapOrderStatusToString(OrderStatus status) {
        return status != null ? status.name() : null;
    }

    @Named("stringToPaymentStatus")
    default PaymentStatus mapStringToPaymentStatus(String paymentStatus) {
        if (paymentStatus == null || paymentStatus.isBlank()) {
            return null;
        }
        try {
            return PaymentStatus.valueOf(paymentStatus.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid Payment Status: " + paymentStatus);
        }
    }





}
