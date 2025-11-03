package com.example.reactivedemo.exception;

/**
 * Custom exception thrown when a product is not found
 * Extends RuntimeException for unchecked exception handling
 * 
 * @author Your Name
 * @version 1.0
 */
public class ProductNotFoundException extends RuntimeException {
    
    private String productId;
    
    /**
     * Constructor with message
     * 
     * @param message Error message
     */
    public ProductNotFoundException(String message) {
        super(message);
    }
    
    /**
     * Constructor with message and product ID
     * 
     * @param message Error message
     * @param productId Product ID that was not found
     */
    public ProductNotFoundException(String message, String productId) {
        super(message);
        this.productId = productId;
    }
    
    /**
     * Constructor with message and cause
     * 
     * @param message Error message
     * @param cause Root cause
     */
    public ProductNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
    
    /**
     * Get product ID
     * 
     * @return Product ID
     */
    public String getProductId() {
        return productId;
    }
}