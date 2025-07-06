package com.dhi.store.model.dtos.product;


import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductRequest {
    @NotBlank(message = "Name cannot be blank")
    private String name;
    private Double price;
    private String description;
    private Long categoryID;
}
