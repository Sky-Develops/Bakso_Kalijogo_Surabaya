package com.skydevelops.baksokalijogo.dto.request.category;

import com.skydevelops.baksokalijogo.constant.MessageConstants;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CategoryCreateRequest {
    @NotBlank(message = MessageConstants.NAME_REQUIRED)
    private String name;
}
