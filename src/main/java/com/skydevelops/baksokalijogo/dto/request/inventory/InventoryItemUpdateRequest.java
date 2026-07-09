package com.skydevelops.baksokalijogo.dto.request.inventory;

import com.skydevelops.baksokalijogo.constant.MessageConstants;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class InventoryItemUpdateRequest {
    @NotNull(message = "Id is required")
    private UUID id;

    @NotBlank(message = MessageConstants.NAME_REQUIRED)
    private String name;

    @NotNull(message = "Stock is required")
    @PositiveOrZero(message = "Stock must be zero or positive")
    private BigDecimal stock;

    @NotBlank(message = "Unit is required")
    private String unit;

    private UUID supplierId;
}
