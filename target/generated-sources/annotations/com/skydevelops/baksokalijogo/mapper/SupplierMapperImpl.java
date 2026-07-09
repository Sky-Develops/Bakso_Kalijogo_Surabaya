package com.skydevelops.baksokalijogo.mapper;

import com.skydevelops.baksokalijogo.dto.request.supplier.SupplierCreateRequest;
import com.skydevelops.baksokalijogo.dto.request.supplier.SupplierUpdateRequest;
import com.skydevelops.baksokalijogo.dto.response.supplier.SupplierResponse;
import com.skydevelops.baksokalijogo.entity.Supplier;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-09T10:43:53+0700",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 23.0.1 (Oracle Corporation)"
)
@Component
public class SupplierMapperImpl implements SupplierMapper {

    @Override
    public Supplier toEntity(SupplierCreateRequest request) {
        if ( request == null ) {
            return null;
        }

        Supplier.SupplierBuilder<?, ?> supplier = Supplier.builder();

        supplier.name( request.getName() );
        supplier.contact( request.getContact() );
        supplier.address( request.getAddress() );

        return supplier.build();
    }

    @Override
    public void updateEntity(SupplierUpdateRequest request, Supplier supplier) {
        if ( request == null ) {
            return;
        }

        if ( request.getId() != null ) {
            supplier.setId( request.getId() );
        }
        if ( request.getName() != null ) {
            supplier.setName( request.getName() );
        }
        if ( request.getContact() != null ) {
            supplier.setContact( request.getContact() );
        }
        if ( request.getAddress() != null ) {
            supplier.setAddress( request.getAddress() );
        }
    }

    @Override
    public SupplierResponse toResponse(Supplier supplier) {
        if ( supplier == null ) {
            return null;
        }

        SupplierResponse.SupplierResponseBuilder supplierResponse = SupplierResponse.builder();

        supplierResponse.id( supplier.getId() );
        supplierResponse.name( supplier.getName() );
        supplierResponse.contact( supplier.getContact() );
        supplierResponse.address( supplier.getAddress() );
        supplierResponse.createdAt( supplier.getCreatedAt() );
        supplierResponse.updatedAt( supplier.getUpdatedAt() );

        return supplierResponse.build();
    }
}
