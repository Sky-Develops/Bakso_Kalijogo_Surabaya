package com.skydevelops.baksokalijogo.common.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SuccessResponse<T> extends BaseResponse<T> {

    public SuccessResponse(String message, T data) {
        super(true, message, data);
    }
    
    public SuccessResponse(T data) {
        super(true, "Success", data);
    }
}
