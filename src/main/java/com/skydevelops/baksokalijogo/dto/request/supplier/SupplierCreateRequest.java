package com.skydevelops.baksokalijogo.dto.request.supplier;

import com.skydevelops.baksokalijogo.constant.MessageConstants;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SupplierCreateRequest {
    @NotBlank(message = MessageConstants.NAME_REQUIRED)
    private String name;

    private String contact;

    private String address;
}
