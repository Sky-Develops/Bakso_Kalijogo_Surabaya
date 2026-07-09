package com.skydevelops.baksokalijogo.repository;

import com.skydevelops.baksokalijogo.entity.OrderItem;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, UUID>, JpaSpecificationExecutor<OrderItem> {
    
    @EntityGraph(attributePaths = {"product"})
    List<OrderItem> findByOrderId(UUID orderId);
}
