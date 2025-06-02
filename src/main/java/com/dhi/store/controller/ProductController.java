package com.dhi.store.controller;

import com.dhi.store.dtos.product.ProductDto;
import com.dhi.store.dtos.product.ProductRequest;
import com.dhi.store.dtos.user.UserRequest;
import com.dhi.store.entities.Product;
import com.dhi.store.repository.ProductRepository;
import com.dhi.store.service.product.IProductService;
import org.jetbrains.annotations.NotNull;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/api")
public class ProductController {

    IProductService productService;
    private final ProductRepository productRepository;

    public ProductController(IProductService productService,
                             ProductRepository productRepository) {
        this.productService = productService;
        this.productRepository = productRepository;
    }

    @GetMapping("/product")
    public ResponseEntity getAllProducts(@RequestParam(name = "trie", defaultValue = "name") String sort) {
        System.out.println("sort: " + sort);
        List<ProductDto> products = productService.listProducts(sort);
        return ResponseEntity.ok(products);
    }

    @PostMapping("/product")
    public ResponseEntity createProduct(@RequestBody @NotNull ProductRequest productRequest, @RequestHeader("Authorization") String authorization) {
        String test = "test for debugin";
        System.out.println(productRequest);

        System.out.println("Authorization: " + authorization);

        //productService.postProduct(productRequest);
        return ResponseEntity.ok("Product created successfully");
    }

    @RequestMapping("/product/{id}")
    public ResponseEntity getProductById(@PathVariable Long id) {

        Optional<Product> product = productRepository.findById(id);


        if (product.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(product);
    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity deleteProduct(@PathVariable Long id) {
        // Logic to delete the product
        Optional<Product> product = productRepository.findById(id);

        if (product.isPresent()) {
            productRepository.delete(product.get());
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
            //throw new RuntimeException("Product not found");
        }
    }

    @PatchMapping("/product/{id}")
    public ResponseEntity updateProduct(@RequestBody ProductRequest productRequest, @PathVariable Long id) {
        // Logic to update the product
        Optional<Product> product = productRepository.findById(id);

        if (product.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        // Update the product with the new details from productRequest
        Product existingProduct = product.get();
        existingProduct.setName(productRequest.getName());
        existingProduct.setDescription(productRequest.getDescription());
        existingProduct.setPrice(productRequest.getPrice());
        existingProduct.setCategoryID(productRequest.getCategoryID());

        productRepository.save(existingProduct);
        return ResponseEntity.ok().build();

    }
}
