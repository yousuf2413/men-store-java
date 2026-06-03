package com.store.product.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProductSizeResponse {
    
    private Long id;
    private String size;
    private Integer stock;
}
