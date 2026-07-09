package com.skydevelops.baksokalijogo.dto.request.table;

import com.skydevelops.baksokalijogo.constant.MessageConstants;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class TableCreateRequest {
    @NotNull(message = MessageConstants.TABLE_NUMBER_REQUIRED)
    @Positive(message = "Table number must be positive")
    private Integer tableNumber;
}
