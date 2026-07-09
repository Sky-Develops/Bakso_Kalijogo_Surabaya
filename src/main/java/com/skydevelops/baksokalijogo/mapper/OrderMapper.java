package com.skydevelops.baksokalijogo.mapper;

import com.skydevelops.baksokalijogo.dto.request.category.*;
import com.skydevelops.baksokalijogo.dto.request.product.*;
import com.skydevelops.baksokalijogo.dto.request.table.*;
import com.skydevelops.baksokalijogo.dto.request.order.*;
import com.skydevelops.baksokalijogo.dto.request.payment.*;
import com.skydevelops.baksokalijogo.dto.request.supplier.*;
import com.skydevelops.baksokalijogo.dto.request.inventory.*;
import com.skydevelops.baksokalijogo.dto.response.category.*;
import com.skydevelops.baksokalijogo.dto.response.product.*;
import com.skydevelops.baksokalijogo.dto.response.table.*;
import com.skydevelops.baksokalijogo.dto.response.order.*;
import com.skydevelops.baksokalijogo.dto.response.payment.*;
import com.skydevelops.baksokalijogo.dto.response.supplier.*;
import com.skydevelops.baksokalijogo.dto.response.inventory.*;
import com.skydevelops.baksokalijogo.dto.response.auth.*;


import com.skydevelops.baksokalijogo.entity.Order;
import com.skydevelops.baksokalijogo.entity.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, uses = {TableMapper.class, UserMapper.class, ProductMapper.class, PaymentMapper.class})
public interface OrderMapper {
    @Mapping(target = "restaurantTable", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "orderItems", ignore = true)
    Order toEntity(OrderCreateRequest request);

    @Mapping(target = "product", ignore = true)
    OrderItem toEntity(OrderItemCreateRequest request);

    OrderResponse toResponse(Order order);
    OrderItemResponse toResponse(OrderItem orderItem);
}
