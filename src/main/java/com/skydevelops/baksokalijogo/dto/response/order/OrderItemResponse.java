package com.skydevelops.baksokalijogo.dto.response.order;

import lombok.Value;
import lombok.Builder;
import com.skydevelops.baksokalijogo.dto.response.product.ProductResponse;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

@Value
@Builder
public class OrderItemResponse {
    private UUID id;
    private ProductResponse product;
    private Integer quantity;
    private BigDecimal price;
    private String notes;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;
}
