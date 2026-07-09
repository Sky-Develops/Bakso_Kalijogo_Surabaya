package com.skydevelops.baksokalijogo.repository;

import com.skydevelops.baksokalijogo.entity.Order;
import com.skydevelops.baksokalijogo.enums.OrderStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface OrderRepository extends JpaRepository<Order, UUID>, JpaSpecificationExecutor<Order> {
    
    Optional<Order> findByOrderNumber(String orderNumber);
    
    @EntityGraph(attributePaths = {"restaurantTable", "user"})
    Page<Order> findAll(Pageable pageable);

    @EntityGraph(attributePaths = {"restaurantTable", "user", "orderItems", "orderItems.product", "payments"})
    Optional<Order> findById(UUID id);

    Page<Order> findByStatus(OrderStatus status, Pageable pageable);
    Page<Order> findByUserId(UUID userId, Pageable pageable);
}
