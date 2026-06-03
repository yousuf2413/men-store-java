package com.store.product.controller;

import com.store.product.dto.ProductRequest;
import com.store.product.entity.Product;
import com.store.product.service.FileStorageService;
import com.store.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/admin/products")
@RequiredArgsConstructor
public class ProductAdminController {
    
    private final ProductService productService;
    private final FileStorageService storageService;
    
    @PostMapping
    public ResponseEntity<Product> create(
            @RequestBody ProductRequest request) {
        
        return ResponseEntity.ok(
                productService.create(request));
    }
    
    @PostMapping(
            value = "/images",
            consumes =
                    MediaType.MULTIPART_FORM_DATA_VALUE)
    public String upload(
            @RequestParam MultipartFile file) {
        
        return storageService.upload(file);
    }
}
