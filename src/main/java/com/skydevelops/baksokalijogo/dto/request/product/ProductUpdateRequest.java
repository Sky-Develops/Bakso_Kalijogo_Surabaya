package com.skydevelops.baksokalijogo.dto.request.product;

import com.skydevelops.baksokalijogo.constant.MessageConstants;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class ProductUpdateRequest {
    @NotNull(message = "Id is required")
    private UUID id;

    private String sku;

    @NotBlank(message = MessageConstants.NAME_REQUIRED)
    private String name;

    private String description;

    @NotNull(message = MessageConstants.PRICE_REQUIRED)
    @PositiveOrZero(message = MessageConstants.PRICE_POSITIVE)
    private BigDecimal price;

    private String imageUrl;

    @NotNull(message = "Availability status is required")
    private Boolean isAvailable;

    @NotNull(message = "Best seller status is required")
    private Boolean isBestSeller;

    @NotNull(message = MessageConstants.CATEGORY_ID_REQUIRED)
    private UUID categoryId;
}
