package com.mentor.springsecurity1.orders.entity;

import com.mentor.springsecurity1.payments.entity.Payment;
import com.mentor.springsecurity1.Share.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import com.mentor.springsecurity1.user.entity.User;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "orders")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Order extends BaseEntity {

    @Column(name = "order_number", nullable = false, unique = true, length = 50)
    private String orderNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private OrderStatus status = OrderStatus.PENDING;

    @Column(name = "total_amount", nullable = false, precision = 12, scale = 2)
    private BigDecimal totalAmount;

    @OneToOne(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Payment payment;

    @Column(nullable = false, precision = 12, scale = 2)
    @Builder.Default
    private BigDecimal subtotal = BigDecimal.ZERO;

    @Column(name = "discountAmount",precision = 12, scale = 2)
    @Builder.Default
    private BigDecimal discountAmount = BigDecimal.ZERO;

    @Column(name = "shippingFee" ,precision = 12, scale = 2)
    @Builder.Default
    private BigDecimal shippingFee = BigDecimal.ZERO;

    @Column(columnDefinition = "TEXT")
    private String note;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @OneToMany(
            mappedBy = "order",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY,
            orphanRemoval = true

    )
    @Builder.Default
    private List<Order_Item> items = new ArrayList<>();

    public void addItem(Order_Item item) {
        items.add(item);
        item.setOrder(this);
    }
    public void removeItem(Order_Item item) {
        items.remove(item);
        item.setOrder(null);
    }
    public void calculateTotalAmount() {

        this.subtotal = items.stream()
                .map(item -> item.getUnitPrice()
                        .multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        this.totalAmount = subtotal
                .subtract(discountAmount)
                .add(shippingFee);
        if (discountAmount.compareTo(BigDecimal.ZERO) > 0) {
            this.totalAmount = this.totalAmount.add(discountAmount);
        }

        if (shippingFee ==null){
            shippingFee = BigDecimal.ZERO;
        }
    }
}