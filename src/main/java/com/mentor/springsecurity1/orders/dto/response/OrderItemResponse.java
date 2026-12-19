package com.mentor.springsecurity1.orders.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemResponse {

    private String orderId;

    private String orderNumber;

    private BigDecimal Price;

    private BigDecimal subtotal;

    private Integer quantity;

    private String productName;

    private Long productId;

    private String productImage;

    private String currency;



}
