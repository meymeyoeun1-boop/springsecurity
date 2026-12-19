package com.mentor.springsecurity1.orders.entity;


import com.mentor.springsecurity1.Share.BaseEntity;
import com.mentor.springsecurity1.products.entity.Product;
import jakarta.persistence.*;

import lombok.*;


import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "order_items")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItem extends BaseEntity {

    @Column(name ="product_name", nullable = false)
    private String productName;

    private OrderStatus status;

    @Column(name= "unit_price", nullable = false,precision = 19,scale = 2)
    private BigDecimal unitPrice;

    @Column(name = "subtotal", nullable = false, precision = 12, scale = 2)
    private BigDecimal subtotal;

    @Column(nullable = false)
    private Integer quantity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;


    public BigDecimal getUnitPrice() {
        return this.unitPrice;
    }

    public BigDecimal calculateSubtotal() {
        return unitPrice.multiply(
                BigDecimal.valueOf(quantity)
        );
    }
}
