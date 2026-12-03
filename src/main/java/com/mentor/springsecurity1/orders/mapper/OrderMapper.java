package com.mentor.springsecurity1.orders.mapper;

import com.mentor.springsecurity1.orders.dto.response.OrderResponse;
import com.mentor.springsecurity1.orders.entity.Order;
import org.antlr.v4.runtime.tree.pattern.ParseTreePattern;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.data.domain.Page;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(source = "orderNumber", target = "orderNumber")
    @Mapping(source = "status", target = "status")
    @Mapping(target = "note", ignore = true)
    @Mapping(target = "items", ignore = true)
    OrderResponse toResponse(Order order);


}
