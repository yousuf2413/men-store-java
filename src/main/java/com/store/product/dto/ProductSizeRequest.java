package com.store.product.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class ProductSizeRequest {
    
    @NotBlank
    private String size;
    
    @PositiveOrZero
    private Integer stock;
}