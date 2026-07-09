package com.skydevelops.baksokalijogo.dto.response.table;

import com.skydevelops.baksokalijogo.enums.TableStatus;
import lombok.Value;
import lombok.Builder;

import java.time.ZonedDateTime;
import java.util.UUID;

@Value
@Builder
public class TableResponse {
    private UUID id;
    private Integer tableNumber;
    private TableStatus status;
    private String qrToken;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;
}
