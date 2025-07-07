package com.dhi.store.service.product;

import com.dhi.store.mappers.IProductMapper;
import com.dhi.store.model.dtos.product.ProductDto;
import com.dhi.store.model.dtos.product.ProductRequest;
import com.dhi.store.model.entity.Product;
import com.dhi.store.model.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;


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

    @Override
    public Optional<ProductDto> getProductById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Product ID cannot be null");
        }
        return productRepository.findById(id)
                .map(productMapper::toDto)
                .or(Optional::empty);
    }

    @Override
    public Optional<ProductDto> updateProduct(Long id, ProductRequest productRequest) {
        if (id == null || productRequest == null) {
            throw new IllegalArgumentException("Product ID and request cannot be null");
        }
        Optional<Product> productExist = productRepository.findById(id);

        if (productExist.isEmpty()) {
            return Optional.empty();
        }
        return productRepository.findById(id)
                .map(existingProduct -> {
                    existingProduct.setName(productRequest.getName());
                    existingProduct.setDescription(productRequest.getDescription());
                    existingProduct.setPrice(productRequest.getPrice());
                    existingProduct.setCategoryID(productRequest.getCategoryID());
                    productRepository.save(existingProduct);
                    return productMapper.toDto(existingProduct);
                });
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
