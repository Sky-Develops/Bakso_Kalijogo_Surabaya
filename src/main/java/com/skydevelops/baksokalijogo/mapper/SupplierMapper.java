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

import com.skydevelops.baksokalijogo.entity.Supplier;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SupplierMapper {
    Supplier toEntity(SupplierCreateRequest request);
    @org.mapstruct.BeanMapping(nullValuePropertyMappingStrategy = org.mapstruct.NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(SupplierUpdateRequest request, @MappingTarget Supplier supplier);
    SupplierResponse toResponse(Supplier supplier);
}
