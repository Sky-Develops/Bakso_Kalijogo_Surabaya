package com.skydevelops.baksokalijogo.dto.response.inventory;

import lombok.Value;
import lombok.Builder;
import com.skydevelops.baksokalijogo.dto.response.supplier.SupplierResponse;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

@Value
@Builder
public class InventoryItemResponse {
    private UUID id;
    private String name;
    private BigDecimal stock;
    private String unit;
    private SupplierResponse supplier;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;
}
