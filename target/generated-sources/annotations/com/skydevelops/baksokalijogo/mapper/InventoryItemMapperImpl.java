package com.skydevelops.baksokalijogo.mapper;

import com.skydevelops.baksokalijogo.dto.request.inventory.InventoryItemCreateRequest;
import com.skydevelops.baksokalijogo.dto.request.inventory.InventoryItemUpdateRequest;
import com.skydevelops.baksokalijogo.dto.response.inventory.InventoryItemResponse;
import com.skydevelops.baksokalijogo.entity.InventoryItem;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-09T10:43:52+0700",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 23.0.1 (Oracle Corporation)"
)
@Component
public class InventoryItemMapperImpl implements InventoryItemMapper {

    @Autowired
    private SupplierMapper supplierMapper;

    @Override
    public InventoryItem toEntity(InventoryItemCreateRequest request) {
        if ( request == null ) {
            return null;
        }

        InventoryItem.InventoryItemBuilder<?, ?> inventoryItem = InventoryItem.builder();

        inventoryItem.name( request.getName() );
        inventoryItem.stock( request.getStock() );
        inventoryItem.unit( request.getUnit() );

        return inventoryItem.build();
    }

    @Override
    public void updateEntity(InventoryItemUpdateRequest request, InventoryItem inventoryItem) {
        if ( request == null ) {
            return;
        }

        if ( request.getId() != null ) {
            inventoryItem.setId( request.getId() );
        }
        if ( request.getName() != null ) {
            inventoryItem.setName( request.getName() );
        }
        if ( request.getStock() != null ) {
            inventoryItem.setStock( request.getStock() );
        }
        if ( request.getUnit() != null ) {
            inventoryItem.setUnit( request.getUnit() );
        }
    }

    @Override
    public InventoryItemResponse toResponse(InventoryItem inventoryItem) {
        if ( inventoryItem == null ) {
            return null;
        }

        InventoryItemResponse.InventoryItemResponseBuilder inventoryItemResponse = InventoryItemResponse.builder();

        inventoryItemResponse.id( inventoryItem.getId() );
        inventoryItemResponse.name( inventoryItem.getName() );
        inventoryItemResponse.stock( inventoryItem.getStock() );
        inventoryItemResponse.unit( inventoryItem.getUnit() );
        inventoryItemResponse.supplier( supplierMapper.toResponse( inventoryItem.getSupplier() ) );
        inventoryItemResponse.createdAt( inventoryItem.getCreatedAt() );
        inventoryItemResponse.updatedAt( inventoryItem.getUpdatedAt() );

        return inventoryItemResponse.build();
    }
}
