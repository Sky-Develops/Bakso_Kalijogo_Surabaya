package com.skydevelops.baksokalijogo.dto.request.payment;

import com.skydevelops.baksokalijogo.constant.MessageConstants;

import com.skydevelops.baksokalijogo.enums.PaymentMethod;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class PaymentCreateRequest {
    @NotNull(message = MessageConstants.ORDER_ID_REQUIRED)
    private UUID orderId;

    @NotNull(message = MessageConstants.AMOUNT_REQUIRED)
    @Positive(message = MessageConstants.AMOUNT_POSITIVE)
    private BigDecimal amount;

    @NotNull(message = MessageConstants.PAYMENT_METHOD_REQUIRED)
    private PaymentMethod method;

    private String referenceNumber;
}
