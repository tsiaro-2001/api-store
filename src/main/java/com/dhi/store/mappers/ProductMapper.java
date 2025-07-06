package com.dhi.store.mappers;

import com.dhi.store.model.dtos.product.ProductDto;
import com.dhi.store.model.dtos.product.ProductRequest;
import com.dhi.store.model.entity.Product;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
//@Mapper(builder = @Builder(disableBuilder = false))
public interface ProductMapper {

    ProductDto toDto(Product product);
    Product toDao(ProductRequest productRequest);
}
