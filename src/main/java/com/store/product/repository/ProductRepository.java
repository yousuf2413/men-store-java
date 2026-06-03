package com.store.product.repository;

import com.store.product.entity.Product;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ProductRepository
        extends JpaRepository<Product, Long> {
    
    Page<Product> findByActiveTrue(Pageable pageable);
    
    Page<Product> findByNameContainingIgnoreCase(
            String keyword,
            Pageable pageable
    );
    
    Page<Product> findByCategoryId(
            Long categoryId,
            Pageable pageable
    );
    
    @Query("""
SELECT p
FROM Product p
WHERE p.active = true
AND (
LOWER(p.name)
LIKE LOWER(CONCAT('%',:keyword,'%'))
OR
LOWER(p.brand)
LIKE LOWER(CONCAT('%',:keyword,'%'))
)
""")
    Page<Product> search(
            String keyword,
            Pageable pageable);
}