package com.skydevelops.baksokalijogo.exception;

import com.skydevelops.baksokalijogo.constant.ErrorCode;

public class ConflictException extends BusinessException {
    public ConflictException(String message) {
        super(ErrorCode.CONFLICT, message);
    }
}
