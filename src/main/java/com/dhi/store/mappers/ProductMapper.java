package com.dhi.store.mappers;

import com.dhi.store.model.dtos.product.ProductDto;
import com.dhi.store.model.dtos.product.ProductRequest;
import com.dhi.store.model.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper implements IProductMapper {
    @Override
    public ProductDto toDto(Product product) {
        if (product == null) {
            return null;
        }
        ProductDto productDto = new ProductDto();
        productDto.setName(product.getName());
        productDto.setPrice(product.getPrice());
        productDto.setCategoryID(product.getCategoryID());
        return productDto;
    }

    @Override
    public Product toDao(ProductRequest productRequest) {
        if (productRequest == null) {
            return null;
        }
        Product product = new Product();
        product.setCategoryID(productRequest.getCategoryID());
        product.setName(productRequest.getName());
        product.setPrice(productRequest.getPrice());
        product.setDescription(productRequest.getDescription());
        return product;
    }
}
