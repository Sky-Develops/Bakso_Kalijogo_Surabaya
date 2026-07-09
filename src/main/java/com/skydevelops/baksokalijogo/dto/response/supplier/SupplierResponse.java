package com.skydevelops.baksokalijogo.dto.response.supplier;

import lombok.Value;
import lombok.Builder;

import java.time.ZonedDateTime;
import java.util.UUID;

@Value
@Builder
public class SupplierResponse {
    private UUID id;
    private String name;
    private String contact;
    private String address;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;
}
