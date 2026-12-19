package com.mentor.springsecurity1.orders.entity;

import com.mentor.springsecurity1.payments.entity.Payment;
import com.mentor.springsecurity1.Share.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import com.mentor.springsecurity1.user.entity.User;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import org.hibernate.boot.Metadata;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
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

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_status", length = 20)
    private PaymentStatus paymentStatus;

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

    @Column(name = "shipping_full_name", nullable = false, length = 100)
    private String shippingFullName;

    @Column(name = "shipping_phone", nullable = false, length = 20)
    private String shippingPhone;

    @Column(name = "shipping_address_line", nullable = false)
    private String shippingAddressLine;

    @Column(name = "shipping_address_Id", nullable = false)
    private Integer shippingAddressId;

    @Column(name = "shipping_city", nullable = false, length = 100)
    private String shippingCity;

    @Column(name = "shipping_province", length = 100)
    private String shippingProvince;

    @Column(name = "shipping_postal_code", length = 20)
    private String shippingPostalCode;

    @Column(columnDefinition = "TEXT")
    private String note;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> orderItems = new ArrayList<>();

    @OneToMany(
            mappedBy = "order",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY,
            orphanRemoval = true

    )
    @Builder.Default
    private List<OrderItem> items = new ArrayList<>();


    public void addItem(OrderItem item) {
        items.add(item);
        item.setOrder(this);
    }
    public void removeItem(OrderItem item) {
        items.remove(item);
        item.setOrder(null);
    }
    public void calculateTotalAmount() {

        if (discountAmount == null) {
            discountAmount = BigDecimal.ZERO;
        }

        if (shippingFee ==null){
            shippingFee = BigDecimal.ZERO;
        }

        this.subtotal = items.stream()
                .map(item -> item.getUnitPrice()
                        .multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        this.totalAmount = subtotal
                .subtract(discountAmount)
                .add(shippingFee);

    }

    @PreUpdate
    void preUpdate() {
        this.updatedAt = Instant.now();
    }

    @PrePersist
    void prePersist() {
        this.createdAt = LocalDateTime.from(Instant.now());
        this.updatedAt = Instant.now();
    }
    public void snapshotAddress(Address address) {

        this.shippingFullName = address.getFullName();
        this.shippingPhone = address.getPhone();
        this.shippingAddressId = address.getAddressId();
        this.shippingAddressLine = address.getAddressLine();
        this.shippingCity = address.getCity();
        this.shippingProvince = address.getProvince();
        this.shippingPostalCode = address.getPostalCode();
    }

    public void addOrderItem(OrderItem item) {
        orderItems.add(item);
        item.setOrder(this);
        this.totalAmount = this.totalAmount.add(item.getSubtotal());
    }

    public void Metadata(Metadata metadata,Long userId,String email){

    }


}