package com.mentor.springsecurity1.orders.dto.response;


import com.mentor.springsecurity1.orders.entity.OrderStatus;
import lombok.*;
import org.hibernate.engine.spi.Status;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderResponseDetail {

    private String orderNumber;

    private String userName;

    private OrderStatus orderStatus;

    private BigDecimal orderAmount;

    private Status status;

    private BigDecimal shippingFee;

    private String note;

    private BigDecimal subtotal;

    private BigDecimal discountAmount;

    private BigDecimal totalAmount;

    private Long userId;

    private Integer paidAt;

    private List<OrderItemResponse> items;

}
