package com.store.product.service;

import com.store.product.entity.Category;
import com.store.product.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
    
    private final CategoryRepository categoryRepository;
    
    public Category create(String name,
                           String description) {
        
        if(categoryRepository.existsByName(name)){
            throw new RuntimeException(
                    "Category already exists");
        }
        
        return categoryRepository.save(
                Category.builder()
                        .name(name)
                        .description(description)
                        .build()
        );
    }
    
    public List<Category> getAll() {
        return categoryRepository.findAll();
    }
}
