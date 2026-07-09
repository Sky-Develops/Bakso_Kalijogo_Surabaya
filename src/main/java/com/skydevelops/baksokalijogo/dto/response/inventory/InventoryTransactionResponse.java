package com.skydevelops.baksokalijogo.dto.response.inventory;

import com.skydevelops.baksokalijogo.enums.InventoryTransactionType;
import lombok.Value;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

@Value
@Builder
public class InventoryTransactionResponse {
    private UUID id;
    private InventoryItemResponse inventoryItem;
    private InventoryTransactionType type;
    private BigDecimal quantity;
    private String remarks;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;
}
