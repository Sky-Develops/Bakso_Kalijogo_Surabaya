package com.skydevelops.baksokalijogo.mapper;

import com.skydevelops.baksokalijogo.dto.response.inventory.InventoryTransactionResponse;
import com.skydevelops.baksokalijogo.entity.InventoryTransaction;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-09T10:43:53+0700",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 23.0.1 (Oracle Corporation)"
)
@Component
public class InventoryTransactionMapperImpl implements InventoryTransactionMapper {

    @Autowired
    private InventoryItemMapper inventoryItemMapper;

    @Override
    public InventoryTransactionResponse toResponse(InventoryTransaction inventoryTransaction) {
        if ( inventoryTransaction == null ) {
            return null;
        }

        InventoryTransactionResponse.InventoryTransactionResponseBuilder inventoryTransactionResponse = InventoryTransactionResponse.builder();

        inventoryTransactionResponse.id( inventoryTransaction.getId() );
        inventoryTransactionResponse.inventoryItem( inventoryItemMapper.toResponse( inventoryTransaction.getInventoryItem() ) );
        inventoryTransactionResponse.type( inventoryTransaction.getType() );
        inventoryTransactionResponse.quantity( inventoryTransaction.getQuantity() );
        inventoryTransactionResponse.remarks( inventoryTransaction.getRemarks() );
        inventoryTransactionResponse.createdAt( inventoryTransaction.getCreatedAt() );
        inventoryTransactionResponse.updatedAt( inventoryTransaction.getUpdatedAt() );

        return inventoryTransactionResponse.build();
    }
}
