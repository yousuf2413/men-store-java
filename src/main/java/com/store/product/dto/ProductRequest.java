package com.store.product.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Schema(description = "Product creation request")
public class ProductRequest {
    
    @Schema(example = "Classic Cotton T-Shirt")
    @NotBlank
    private String name;
    
    @NotBlank
    private String description;
    
    @Schema(example = "899")
    @Positive
    private BigDecimal price;
    
    @NotBlank
    private String brand;
    
    @NotNull
    private Long categoryId;
    
    @NotEmpty
    private List<ProductImageRequest> images;
    
    @NotEmpty
    private List<ProductSizeRequest> sizes;
}