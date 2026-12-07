package com.mentor.springsecurity1.orders.dto.response;


import com.mentor.springsecurity1.orders.entity.OrderStatus;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponse {

    private Long id;

    private OrderStatus status;

    private String userName;

    private String orderNumber;

    private BigDecimal totalAmount;

    private BigDecimal subtotal;

    private BigDecimal discountAmount;

    private BigDecimal shippingFee;

    private String note;

    private String paymentMethod;

    private String paymentStatus;

    private List<OrderItemResponse> items;



}
