package com.dhi.store.mappers;

import com.dhi.store.dtos.ProductDto;
import com.dhi.store.dtos.ProductRequest;
import com.dhi.store.entities.Product;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
//@Mapper(builder = @Builder(disableBuilder = false))
public interface ProductMapper {

    ProductDto toDto(Product product);
    Product toDao(ProductRequest productRequest);
}
