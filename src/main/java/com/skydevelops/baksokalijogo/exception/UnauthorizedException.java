package com.skydevelops.baksokalijogo.exception;

import com.skydevelops.baksokalijogo.constant.ErrorCode;

public class UnauthorizedException extends BusinessException {
    public UnauthorizedException(String message) {
        super(ErrorCode.UNAUTHORIZED, message);
    }
}
