package com.mentor.springsecurity1.orders.dto.response;

import com.mentor.springsecurity1.orders.entity.OrderStatus;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderResponseDetail {

    private String orderNumber;

    private OrderStatus orderStatus;

    private BigDecimal shippingFee;

    private String note;

    private BigDecimal subtotal;

    private BigDecimal discountAmount;

    private BigDecimal totalAmount;

    private Long userId;

    private List<OrderItemResponse> items;

}
