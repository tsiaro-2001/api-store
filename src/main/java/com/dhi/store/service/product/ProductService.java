package com.dhi.store.service.product;

import com.dhi.store.dtos.ProductDto;
import com.dhi.store.dtos.ProductRequest;
import com.dhi.store.entities.Product;
import com.dhi.store.mappers.ProductMapper;
import com.dhi.store.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;


@Service
@AllArgsConstructor
public class ProductService implements IProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;



    @Override
    public List<ProductDto> listProducts(String sort) {
        if (!sort.equals("category"))
            sort = "name";


        return productRepository
                .findAll()
                .stream()
                .map(productMapper::toDto)
                .toList();
    }

    @Override
    public void postProduct(ProductRequest product) {
        productRepository.save(productMapper.toDao(product));
    }


    /*
    @Override
    public Optional<ProductDto> getProductById(Long id) {
      return Optional.ofNullable(productRepository.findById(id).map(product -> productMapper.toDto(product))
              .orElseThrow(() -> new RuntimeException("Product not found")));
    }

     */


    // .map(product -> new ProductDto(product.getName(), product.getDescription(), product.getPrice(), product.getCategoryID()))


}
