package com.skydevelops.baksokalijogo.repository;

import com.skydevelops.baksokalijogo.entity.InventoryItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface InventoryItemRepository extends JpaRepository<InventoryItem, UUID>, JpaSpecificationExecutor<InventoryItem> {
    
    @EntityGraph(attributePaths = {"supplier"})
    Page<InventoryItem> findAll(Pageable pageable);

    @EntityGraph(attributePaths = {"supplier"})
    Optional<InventoryItem> findById(UUID id);
}
