package com.skydevelops.baksokalijogo.exception;

import com.skydevelops.baksokalijogo.constant.ErrorCode;

public class ResourceNotFoundException extends BusinessException {
    public ResourceNotFoundException(String message) {
        super(ErrorCode.RESOURCE_NOT_FOUND, message);
    }
}
