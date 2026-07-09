package com.skydevelops.baksokalijogo.dto.response.order;

import com.skydevelops.baksokalijogo.enums.OrderStatus;
import com.skydevelops.baksokalijogo.enums.OrderType;
import lombok.Value;
import lombok.Builder;
import com.skydevelops.baksokalijogo.dto.response.table.TableResponse;
import com.skydevelops.baksokalijogo.dto.response.auth.UserResponse;
import com.skydevelops.baksokalijogo.dto.response.payment.PaymentResponse;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

@Value
@Builder
public class OrderResponse {
    private UUID id;
    private String orderNumber;
    private OrderStatus status;
    private OrderType type;
    private BigDecimal subtotal;
    private BigDecimal discountAmount;
    private BigDecimal taxAmount;
    private BigDecimal serviceCharge;
    private BigDecimal grandTotal;
    private TableResponse restaurantTable;
    private UserResponse user;
    private List<OrderItemResponse> orderItems;
    private List<PaymentResponse> payments;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;
}
