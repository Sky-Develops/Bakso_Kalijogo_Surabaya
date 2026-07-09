package com.skydevelops.baksokalijogo.dto.request.table;

import com.skydevelops.baksokalijogo.constant.MessageConstants;

import com.skydevelops.baksokalijogo.enums.TableStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.util.UUID;

@Data
public class TableUpdateRequest {
    @NotNull(message = "Id is required")
    private UUID id;

    @NotNull(message = MessageConstants.TABLE_NUMBER_REQUIRED)
    @Positive(message = "Table number must be positive")
    private Integer tableNumber;

    @NotNull(message = MessageConstants.STATUS_REQUIRED)
    private TableStatus status;
}
