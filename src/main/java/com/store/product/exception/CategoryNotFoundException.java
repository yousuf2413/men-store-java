package com.store.product.exception;

public class CategoryNotFoundException
        extends RuntimeException {
    
    public CategoryNotFoundException() {
        super("Category not found");
    }
}
