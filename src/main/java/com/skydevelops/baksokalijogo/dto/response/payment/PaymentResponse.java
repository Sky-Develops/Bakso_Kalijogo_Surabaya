package com.skydevelops.baksokalijogo.dto.response.payment;

import com.skydevelops.baksokalijogo.enums.PaymentMethod;
import com.skydevelops.baksokalijogo.enums.PaymentStatus;
import lombok.Value;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

@Value
@Builder
public class PaymentResponse {
    private UUID id;
    private BigDecimal amount;
    private PaymentMethod method;
    private PaymentStatus status;
    private String referenceNumber;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;
}
