package com.store.product.repository;

import com.store.product.entity.ProductSize;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductSizeRepository
        extends JpaRepository<ProductSize, Long> {
}