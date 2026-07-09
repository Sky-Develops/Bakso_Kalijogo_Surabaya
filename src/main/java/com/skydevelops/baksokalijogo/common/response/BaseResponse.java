package com.skydevelops.baksokalijogo.common.response;

import java.time.ZonedDateTime;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public abstract class BaseResponse<T> {
    private boolean success;
    private String message;
    private T data;
    private ZonedDateTime timestamp;

    protected BaseResponse(boolean success, String message, T data) {
        this.success = success;
        this.message = message;
        this.data = data;
        this.timestamp = ZonedDateTime.now();
    }
}
