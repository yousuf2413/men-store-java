package com.store.product.service;

import com.store.product.dto.ProductRequest;
import com.store.product.entity.Category;
import com.store.product.entity.Product;
import com.store.product.entity.ProductImage;
import com.store.product.entity.ProductSize;
import com.store.product.exception.ProductNotFoundException;
import com.store.product.repository.CategoryRepository;
import com.store.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductService {
    
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    
    public Product create(ProductRequest request) {
        
        Category category =
                categoryRepository.findById(
                                request.getCategoryId())
                        .orElseThrow();
        
        Product product = Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .brand(request.getBrand())
                .active(true)
                .createdAt(LocalDateTime.now())
                .category(category)
                .build();
        
        product = productRepository.save(product);
        
        Product finalProduct = product;
        List<ProductImage> images =
                request.getImages()
                        .stream()
                        .map(img -> ProductImage.builder()
                                .imageUrl(img.getImageUrl())
                                .primaryImage(img.isPrimaryImage())
                                .product(finalProduct)
                                .build())
                        .toList();
        
        Product finalProduct1 = product;
        List<ProductSize> sizes =
                request.getSizes()
                        .stream()
                        .map(size -> ProductSize.builder()
                                .size(size.getSize())
                                .stock(size.getStock())
                                .product(finalProduct1)
                                .build())
                        .toList();
        
        product.setImages(images);
        product.setSizes(sizes);
        
        return productRepository.save(product);
    }
    
    @Transactional
    public void delete(Long id) {
        
        Product product = productRepository
                .findById(id)
                .orElseThrow(ProductNotFoundException::new);
        
        product.setActive(false);
    }
}
