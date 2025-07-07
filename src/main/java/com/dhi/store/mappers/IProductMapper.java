package com.dhi.store.mappers;

import com.dhi.store.model.dtos.product.ProductDto;
import com.dhi.store.model.dtos.product.ProductRequest;
import com.dhi.store.model.entity.Product;

public interface IProductMapper {
    public ProductDto toDto(Product product);
    public Product toDao(ProductRequest productRequest);
}
