package com.mentor.springsecurity1.orders.repository;

import com.mentor.springsecurity1.orders.entity.Order;
import com.mentor.springsecurity1.orders.entity.OrderStatus;
import com.mentor.springsecurity1.user.entity.Role;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    Page<Order> findByUserId(Long userId, Pageable pageable);

   Page<Order> findByStatus(OrderStatus status, Pageable pageable);

    Page<Order> findByUserIdAndStatus(Long id, OrderStatus status, Pageable pageable);

    Optional<Order> findByIdAndUserId(Long id, Long userId);

    Optional<Order> findByIdAndStatus(Long id, OrderStatus status);

    boolean existsByOrderNumber(String orderNumber);

    Optional<Order> findByOrderNumber(String orderNumber);

    @Query("SELECT o FROM Order o WHERE o.status = :orderStatus")
    Page<Order> findByOrderStatus(@Param("orderStatus") OrderStatus orderStatus, Pageable pageable);


}
        