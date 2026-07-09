package com.skydevelops.baksokalijogo.mapper;

import com.skydevelops.baksokalijogo.dto.request.category.CategoryCreateRequest;
import com.skydevelops.baksokalijogo.dto.request.category.CategoryUpdateRequest;
import com.skydevelops.baksokalijogo.dto.response.category.CategoryResponse;
import com.skydevelops.baksokalijogo.entity.Category;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-09T10:43:52+0700",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 23.0.1 (Oracle Corporation)"
)
@Component
public class CategoryMapperImpl implements CategoryMapper {

    @Override
    public Category toEntity(CategoryCreateRequest request) {
        if ( request == null ) {
            return null;
        }

        Category.CategoryBuilder<?, ?> category = Category.builder();

        category.name( request.getName() );

        return category.build();
    }

    @Override
    public void updateEntity(CategoryUpdateRequest request, Category category) {
        if ( request == null ) {
            return;
        }

        if ( request.getId() != null ) {
            category.setId( request.getId() );
        }
        if ( request.getName() != null ) {
            category.setName( request.getName() );
        }
    }

    @Override
    public CategoryResponse toResponse(Category category) {
        if ( category == null ) {
            return null;
        }

        CategoryResponse.CategoryResponseBuilder categoryResponse = CategoryResponse.builder();

        categoryResponse.id( category.getId() );
        categoryResponse.name( category.getName() );
        categoryResponse.createdAt( category.getCreatedAt() );
        categoryResponse.updatedAt( category.getUpdatedAt() );

        return categoryResponse.build();
    }
}
