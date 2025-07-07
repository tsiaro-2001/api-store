package com.dhi.store.service.product;

import com.dhi.store.mappers.IProductMapper;
import com.dhi.store.model.dtos.product.ProductDto;
import com.dhi.store.model.dtos.product.ProductRequest;
import com.dhi.store.model.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
@AllArgsConstructor
public class ProductService implements IProductService {
    private final ProductRepository productRepository;
    private final IProductMapper productMapper;

    @Override
    public List<ProductDto> listProducts(String sort) {
        if (!sort.equals("category"))
            sort = "name";

        return productRepository
                .findAll()
                .stream()
                .map(productMapper::toDto)
                .toList();
                //.map(productMapper::toDto)

    }

    @Override
    public void createProduct(ProductRequest product) {
        if (product == null) {
            throw new IllegalArgumentException("Invalid product data");
        }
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
