package com.example.reactivedemo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/**
 * Product entity representing a product in the system
 * Uses Lombok to reduce boilerplate code
 * 
 * @author Your Name
 * @version 1.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {
    
    /**
     * Unique identifier for the product
     */
    @NotBlank(message = "Product ID cannot be blank")
    private String id;
    
    /**
     * Name of the product
     */
    @NotBlank(message = "Product name cannot be blank")
    @Size(min = 2, max = 100, message = "Product name must be between 2 and 100 characters")
    private String name;
    
    /**
     * Description of the product
     */
    @Size(max = 500, message = "Description cannot exceed 500 characters")
    private String description;
    
    /**
     * Price of the product in INR
     */
    @NotNull(message = "Price cannot be null")
    @Positive(message = "Price must be positive")
    private Double price;
    
    /**
     * Custom toString method for better logging
     */
    @Override
    public String toString() {
        return "Product{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", price=" + price +
                '}';
    }
}