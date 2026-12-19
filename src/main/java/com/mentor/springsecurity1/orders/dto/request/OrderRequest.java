package com.mentor.springsecurity1.orders.dto.request;

import com.mentor.springsecurity1.orders.entity.Address;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class OrderRequest{

    private String note;

    private String status;

    private String OrderNumber;

    private Address addressId;

    @NotEmpty(message = "Order must contain at least one item ")
    @Valid
    private List<OrderItemRequest> orderItems;
}
