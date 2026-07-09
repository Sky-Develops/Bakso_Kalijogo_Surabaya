package com.skydevelops.baksokalijogo.exception;

import com.skydevelops.baksokalijogo.constant.ErrorCode;

public class BadRequestException extends BusinessException {
    public BadRequestException(String message) {
        super(ErrorCode.BAD_REQUEST, message);
    }
}
