package com.store.product.repository;

import com.store.product.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository
        extends JpaRepository<Category, Long> {
    
    boolean existsByName(String name);
}