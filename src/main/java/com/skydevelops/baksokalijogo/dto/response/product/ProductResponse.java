package com.skydevelops.baksokalijogo.dto.response.product;

import lombok.Value;
import lombok.Builder;
import com.skydevelops.baksokalijogo.dto.response.category.CategoryResponse;
import java.math.BigDecimal;
import java.util.UUID;
import java.time.ZonedDateTime;

@Value
@Builder
public class ProductResponse {
    private UUID id;
    private String sku;
    private String name;
    private String description;
    private BigDecimal price;
    private String imageUrl;
    private Boolean isAvailable;
    private Boolean isBestSeller;
    private CategoryResponse category;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;
}
