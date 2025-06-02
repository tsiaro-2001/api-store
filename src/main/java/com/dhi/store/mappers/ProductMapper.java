package com.dhi.store.mappers;

import com.dhi.store.dtos.product.ProductDto;
import com.dhi.store.dtos.product.ProductRequest;
import com.dhi.store.entities.Product;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
//@Mapper(builder = @Builder(disableBuilder = false))
public interface ProductMapper {

    ProductDto toDto(Product product);
    Product toDao(ProductRequest productRequest);
}
