package com.skydevelops.baksokalijogo.common.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.skydevelops.baksokalijogo.constant.ErrorCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse extends BaseResponse<Object> {

    private ErrorCode errorCode;
    private Object errors;

    public ErrorResponse(ErrorCode errorCode, String message) {
        super(false, message, null);
        this.errorCode = errorCode;
    }

    public ErrorResponse(ErrorCode errorCode, String message, Object errors) {
        super(false, message, null);
        this.errorCode = errorCode;
        this.errors = errors;
    }
}
