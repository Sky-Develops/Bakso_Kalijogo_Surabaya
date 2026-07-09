package com.skydevelops.baksokalijogo.dto.request.order;

import com.skydevelops.baksokalijogo.enums.OrderType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class OrderCreateRequest {
    @NotNull(message = "Order type is required")
    private OrderType type;

    private UUID restaurantTableId;

    private UUID userId;

    @NotEmpty(message = "Order items cannot be empty")
    @Valid
    private List<OrderItemCreateRequest> items;
}
