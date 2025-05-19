package com.dhi.store.service.product;

import com.dhi.store.dtos.ProductDto;
import com.dhi.store.dtos.ProductRequest;
import com.dhi.store.entities.Product;

import java.util.List;
import java.util.Optional;

public interface IProductService {

    public List<ProductDto> listProducts(String sort);


    public void postProduct(ProductRequest product);

    //public Optional<ProductDto> getProductById(Long id);
}
