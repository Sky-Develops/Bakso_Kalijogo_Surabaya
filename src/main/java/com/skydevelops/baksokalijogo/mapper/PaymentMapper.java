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

import com.skydevelops.baksokalijogo.entity.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PaymentMapper {
    @Mapping(target = "order", ignore = true)
    Payment toEntity(PaymentCreateRequest request);
    
    PaymentResponse toResponse(Payment payment);
}
