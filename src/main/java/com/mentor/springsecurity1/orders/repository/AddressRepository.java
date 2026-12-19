package com.mentor.springsecurity1.orders.repository;

import com.mentor.springsecurity1.orders.entity.Address;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import org.springframework.data.domain.Pageable;
import java.util.Optional;

@Repository
public interface AddressRepository
        extends JpaRepository<Address, Integer> {

    Page<Address> findByUserId(Long userId, Pageable pageable);

    Optional<Address> findByAddressIdAndUserId(
            Integer addressId, Long userId
    );

    boolean existsByUserId(Long userId);

    @Modifying
    @Query("""
        UPDATE Address a
        SET a.isDefault = false
        WHERE a.user.id = :userId
        AND a.isDefault = true
        """)
    void resetDefaultAddressForUser(@Param("userId") Long userId);
}