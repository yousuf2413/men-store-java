package com.store.product.exception;

public class ProductNotFoundException
        extends RuntimeException {
    
    public ProductNotFoundException() {
        super("Product not found");
    }
}
