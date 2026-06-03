package com.store.product.mapper;

import com.store.product.dto.ProductResponse;
import com.store.product.entity.Product;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    
    ProductResponse toResponse(Product product);
    
    List<ProductResponse> toResponseList(
            List<Product> products);
}
