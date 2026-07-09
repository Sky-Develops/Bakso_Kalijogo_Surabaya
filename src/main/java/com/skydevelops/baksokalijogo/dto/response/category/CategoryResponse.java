package com.skydevelops.baksokalijogo.dto.response.category;

import lombok.Value;
import lombok.Builder;
import java.util.UUID;
import java.time.ZonedDateTime;

@Value
@Builder
public class CategoryResponse {
    private UUID id;
    private String name;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;
}
