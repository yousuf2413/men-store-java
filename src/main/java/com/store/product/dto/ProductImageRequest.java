package com.store.product.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProductImageRequest {
    
    @NotBlank
    private String imageUrl;
    
    private boolean primaryImage;
}
