package com.store.product.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
public class ProductResponse {
    
    private Long id;
    
    private String name;
    
    private String description;
    
    private BigDecimal price;
    
    private String brand;
    
    private CategoryResponse category;
    
    private List<ProductImageResponse> images;
    
    private List<ProductSizeResponse> sizes;
}
