package com.dhi.store.controller;

import com.dhi.store.dtos.ProductDto;
import com.dhi.store.dtos.ProductRequest;
import com.dhi.store.service.product.IProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/api")
public class ProductController {

    IProductService productService;

    public ProductController(IProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/product")
    public ResponseEntity getAllProducts(@RequestParam(name = "trie", defaultValue = "name") String sort) {
        System.out.println("sort: " + sort);
        List<ProductDto> products = productService.listProducts(sort);
        return ResponseEntity.ok(products);
    }

    @PostMapping("/product")
    public  ResponseEntity createProduct(ProductRequest productRequest) {


        productService.postProduct(productRequest);
        return ResponseEntity.ok("Product created successfully");
    }

    @RequestMapping("/product/{id}")
    public ResponseEntity getProductById(@PathVariable Long id) {

        //Optional<ProductDto> product = productService.getProductById(id);

        Optional<ProductDto> product = null;

        if (product.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(product);
    }

}
