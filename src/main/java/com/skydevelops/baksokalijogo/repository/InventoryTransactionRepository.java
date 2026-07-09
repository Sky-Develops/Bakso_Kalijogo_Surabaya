package com.skydevelops.baksokalijogo.repository;

import com.skydevelops.baksokalijogo.entity.InventoryTransaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface InventoryTransactionRepository extends JpaRepository<InventoryTransaction, UUID>, JpaSpecificationExecutor<InventoryTransaction> {
    
    @EntityGraph(attributePaths = {"inventoryItem"})
    Page<InventoryTransaction> findByInventoryItemId(UUID inventoryItemId, Pageable pageable);
}
