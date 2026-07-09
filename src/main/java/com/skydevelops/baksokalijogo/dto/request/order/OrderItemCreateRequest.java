package com.skydevelops.baksokalijogo.dto.request.order;

import com.skydevelops.baksokalijogo.constant.MessageConstants;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.util.UUID;

@Data
public class OrderItemCreateRequest {
    @NotNull(message = MessageConstants.PRODUCT_ID_REQUIRED)
    private UUID productId;

    @NotNull(message = MessageConstants.QUANTITY_REQUIRED)
    @Positive(message = MessageConstants.QUANTITY_POSITIVE)
    private Integer quantity;

    private String notes;
}
