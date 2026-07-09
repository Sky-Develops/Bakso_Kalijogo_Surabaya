package com.skydevelops.baksokalijogo.repository;

import com.skydevelops.baksokalijogo.entity.RestaurantTable;
import com.skydevelops.baksokalijogo.enums.TableStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface RestaurantTableRepository extends JpaRepository<RestaurantTable, UUID>, JpaSpecificationExecutor<RestaurantTable> {
    Optional<RestaurantTable> findByTableNumber(Integer tableNumber);
    Optional<RestaurantTable> findByQrToken(String qrToken);
    List<RestaurantTable> findByStatus(TableStatus status);
    boolean existsByTableNumber(Integer tableNumber);
}
