package com.dhi.store.controller;

import com.dhi.store.dtos.ProductDto;
import com.dhi.store.entities.Product;
import com.dhi.store.service.product.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class ProductControllerTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ProductService productService;

    ProductDto productDto;
    Product product;

    @BeforeEach
    void setUp() {
        System.out.println("Setting up test data");
        // Initialize any required data or mocks here
    }

    void getAllProducts_return_response() {

        /*
        mockMvc.perform(MockMvcRequestBuilders.get("/api/product/{id}", existingEmployee.getId())
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(existingEmployee.getId()))
                .andExpect(jsonPath("$.firstName").value(validEmployeeDto.getFirstName()));


         */

        // Test logic for getAllProducts

        // Mock the ProductService to return a list of products

        // Call the getAllProducts method
        // Assert the response

    }

}
