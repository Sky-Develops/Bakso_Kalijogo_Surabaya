package com.skydevelops.baksokalijogo.mapper;

import com.skydevelops.baksokalijogo.dto.request.product.ProductCreateRequest;
import com.skydevelops.baksokalijogo.dto.request.product.ProductUpdateRequest;
import com.skydevelops.baksokalijogo.dto.response.product.ProductResponse;
import com.skydevelops.baksokalijogo.entity.Product;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-09T10:43:53+0700",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 23.0.1 (Oracle Corporation)"
)
@Component
public class ProductMapperImpl implements ProductMapper {

    @Autowired
    private CategoryMapper categoryMapper;

    @Override
    public Product toEntity(ProductCreateRequest request) {
        if ( request == null ) {
            return null;
        }

        Product.ProductBuilder<?, ?> product = Product.builder();

        product.sku( request.getSku() );
        product.name( request.getName() );
        product.description( request.getDescription() );
        product.price( request.getPrice() );
        product.imageUrl( request.getImageUrl() );
        product.isAvailable( request.getIsAvailable() );
        product.isBestSeller( request.getIsBestSeller() );

        return product.build();
    }

    @Override
    public void updateEntity(ProductUpdateRequest request, Product product) {
        if ( request == null ) {
            return;
        }

        if ( request.getId() != null ) {
            product.setId( request.getId() );
        }
        if ( request.getSku() != null ) {
            product.setSku( request.getSku() );
        }
        if ( request.getName() != null ) {
            product.setName( request.getName() );
        }
        if ( request.getDescription() != null ) {
            product.setDescription( request.getDescription() );
        }
        if ( request.getPrice() != null ) {
            product.setPrice( request.getPrice() );
        }
        if ( request.getImageUrl() != null ) {
            product.setImageUrl( request.getImageUrl() );
        }
        if ( request.getIsAvailable() != null ) {
            product.setIsAvailable( request.getIsAvailable() );
        }
        if ( request.getIsBestSeller() != null ) {
            product.setIsBestSeller( request.getIsBestSeller() );
        }
    }

    @Override
    public ProductResponse toResponse(Product product) {
        if ( product == null ) {
            return null;
        }

        ProductResponse.ProductResponseBuilder productResponse = ProductResponse.builder();

        productResponse.id( product.getId() );
        productResponse.sku( product.getSku() );
        productResponse.name( product.getName() );
        productResponse.description( product.getDescription() );
        productResponse.price( product.getPrice() );
        productResponse.imageUrl( product.getImageUrl() );
        productResponse.isAvailable( product.getIsAvailable() );
        productResponse.isBestSeller( product.getIsBestSeller() );
        productResponse.category( categoryMapper.toResponse( product.getCategory() ) );
        productResponse.createdAt( product.getCreatedAt() );
        productResponse.updatedAt( product.getUpdatedAt() );

        return productResponse.build();
    }
}
