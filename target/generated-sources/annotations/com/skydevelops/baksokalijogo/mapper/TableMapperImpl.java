package com.skydevelops.baksokalijogo.mapper;

import com.skydevelops.baksokalijogo.dto.request.table.TableCreateRequest;
import com.skydevelops.baksokalijogo.dto.request.table.TableUpdateRequest;
import com.skydevelops.baksokalijogo.dto.response.table.TableResponse;
import com.skydevelops.baksokalijogo.entity.RestaurantTable;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-09T10:43:53+0700",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 23.0.1 (Oracle Corporation)"
)
@Component
public class TableMapperImpl implements TableMapper {

    @Override
    public RestaurantTable toEntity(TableCreateRequest request) {
        if ( request == null ) {
            return null;
        }

        RestaurantTable.RestaurantTableBuilder<?, ?> restaurantTable = RestaurantTable.builder();

        restaurantTable.tableNumber( request.getTableNumber() );

        return restaurantTable.build();
    }

    @Override
    public void updateEntity(TableUpdateRequest request, RestaurantTable restaurantTable) {
        if ( request == null ) {
            return;
        }

        if ( request.getId() != null ) {
            restaurantTable.setId( request.getId() );
        }
        if ( request.getTableNumber() != null ) {
            restaurantTable.setTableNumber( request.getTableNumber() );
        }
        if ( request.getStatus() != null ) {
            restaurantTable.setStatus( request.getStatus() );
        }
    }

    @Override
    public TableResponse toResponse(RestaurantTable restaurantTable) {
        if ( restaurantTable == null ) {
            return null;
        }

        TableResponse.TableResponseBuilder tableResponse = TableResponse.builder();

        tableResponse.id( restaurantTable.getId() );
        tableResponse.tableNumber( restaurantTable.getTableNumber() );
        tableResponse.status( restaurantTable.getStatus() );
        tableResponse.qrToken( restaurantTable.getQrToken() );
        tableResponse.createdAt( restaurantTable.getCreatedAt() );
        tableResponse.updatedAt( restaurantTable.getUpdatedAt() );

        return tableResponse.build();
    }
}
