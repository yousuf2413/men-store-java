package com.store.product.controller;

import com.store.product.entity.Product;
import com.store.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    
    private final ProductRepository productRepository;
    
    @GetMapping
    public Page<Product> getProducts(
            @RequestParam(defaultValue="0")
            int page,
            
            @RequestParam(defaultValue="10")
            int size) {
        
        return productRepository.findByActiveTrue(
                PageRequest.of(page,size));
    }
    
    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id){
        
        return productRepository.findById(id)
                .orElseThrow();
    }
    
    @GetMapping("/search")
    public Page<Product> search(
            @RequestParam String keyword,
            @RequestParam(defaultValue="0")
            int page,
            @RequestParam(defaultValue="10")
            int size) {
        
        return productRepository
                .findByNameContainingIgnoreCase(
                        keyword,
                        PageRequest.of(page,size));
    }
    
    @GetMapping("/category/{categoryId}")
    public Page<Product> categoryProducts(
            @PathVariable Long categoryId,
            @RequestParam(defaultValue="0")
            int page,
            @RequestParam(defaultValue="10")
            int size) {
        
        return productRepository.findByCategoryId(
                categoryId,
                PageRequest.of(page,size));
    }
}
