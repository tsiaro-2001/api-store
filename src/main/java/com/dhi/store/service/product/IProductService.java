package com.dhi.store.service.product;

import com.dhi.store.model.dtos.product.ProductDto;
import com.dhi.store.model.dtos.product.ProductRequest;

import java.util.List;

public interface IProductService {

    public List<ProductDto> listProducts(String sort);


    public void createProduct(ProductRequest product);

    //public Optional<ProductDto> getProductById(Long id);
}
