package com.dhi.store.service.product;

import com.dhi.store.model.dtos.product.ProductDto;
import com.dhi.store.model.dtos.product.ProductRequest;

import java.util.List;
import java.util.Optional;

public interface IProductService {

    public List<ProductDto> listProducts(String sort);


    public void createProduct(ProductRequest product);

    public Optional<ProductDto> getProductById(Long id);

    public Optional<ProductDto> updateProduct(Long id, ProductRequest productRequest);
}
