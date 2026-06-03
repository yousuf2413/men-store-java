package com.store.product.controller;

import com.store.product.entity.Category;
import com.store.product.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/categories")
@RequiredArgsConstructor
public class CategoryAdminController {
    
    private final CategoryService categoryService;
    
    @PostMapping
    public ResponseEntity<Category> create(
            @RequestBody Category category) {
        
        return ResponseEntity.ok(
                categoryService.create(
                        category.getName(),
                        category.getDescription()
                )
        );
    }
    
    @GetMapping
    public List<Category> getAll() {
        return categoryService.getAll();
    }
}