package com.skydevelops.baksokalijogo.dto.request.category;

import com.skydevelops.baksokalijogo.constant.MessageConstants;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.UUID;

@Data
public class CategoryUpdateRequest {
    @NotNull(message = "Id is required")
    private UUID id;

    @NotBlank(message = MessageConstants.NAME_REQUIRED)
    private String name;
}
