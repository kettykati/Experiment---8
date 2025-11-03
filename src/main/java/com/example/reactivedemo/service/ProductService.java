package com.example.reactivedemo.service;

import com.example.reactivedemo.model.Product;
import com.example.reactivedemo.exception.ProductNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Service layer for Product operations using Reactive Programming
 * Demonstrates the use of Flux (0 to N elements) and Mono (0 or 1 element)
 * 
 * @author Your Name
 * @version 1.0
 */
@Service
public class ProductService {
    
    private static final Logger logger = LoggerFactory.getLogger(ProductService.class);
    
    // In-memory data store (simulating database)
    private final List<Product> productList = new ArrayList<>();
    
    /**
     * Constructor initializes sample products
     */
    public ProductService() {
        initializeSampleData();
    }
    
    /**
     * Initialize sample product data
     */
    private void initializeSampleData() {
        productList.add(Product.builder()
                .id("1")
                .name("Laptop")
                .description("High-performance laptop with 16GB RAM and 512GB SSD")
                .price(75000.00)
                .build());
        
        productList.add(Product.builder()
                .id("2")
                .name("Smartphone")
                .description("Latest 5G smartphone with 128GB storage")
                .price(45000.00)
                .build());
        
        productList.add(Product.builder()
                .id("3")
                .name("Tablet")
                .description("10-inch display tablet with stylus support")
                .price(25000.00)
                .build());
        
        productList.add(Product.builder()
                .id("4")
                .name("Headphones")
                .description("Wireless noise-cancelling headphones")
                .price(8000.00)
                .build());
        
        productList.add(Product.builder()
                .id("5")
                .name("Smart Watch")
                .description("Fitness tracking smartwatch with heart rate monitor")
                .price(15000.00)
                .build());
        
        logger.info("Initialized {} sample products", productList.size());
    }
    
    /**
     * Get all products using Flux
     * Flux represents a stream of 0 to N elements
     * Includes artificial delay to demonstrate reactive streaming
     * 
     * @return Flux of Product objects
     */
    public Flux<Product> getAllProducts() {
        logger.info("Fetching all products using Flux");
        return Flux.fromIterable(productList)
                .delayElements(Duration.ofSeconds(1))
                .doOnNext(product -> logger.debug("Emitting product: {}", product.getName()))
                .doOnComplete(() -> logger.info("Completed emitting all products"));
    }
    
    /**
     * Get a single product by ID using Mono
     * Mono represents 0 or 1 element
     * 
     * @param id Product ID
     * @return Mono of Product
     */
    public Mono<Product> getProductById(String id) {
        logger.info("Fetching product with ID: {}", id);
        
        Optional<Product> product = productList.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
        
        if (product.isEmpty()) {
            logger.warn("Product not found with ID: {}", id);
            return Mono.error(new ProductNotFoundException("Product with ID " + id + " not found"));
        }
        
        return Mono.just(product.get())
                .delayElement(Duration.ofMillis(500))
                .doOnNext(p -> logger.debug("Found product: {}", p.getName()));
    }
    
    /**
     * Add a new product
     * Returns Mono of the created product
     * 
     * @param product Product to add
     * @return Mono of Product
     */
    public Mono<Product> addProduct(Product product) {
        logger.info("Adding new product: {}", product.getName());
        
        // Check if product ID already exists
        boolean exists = productList.stream()
                .anyMatch(p -> p.getId().equals(product.getId()));
        
        if (exists) {
            logger.warn("Product with ID {} already exists", product.getId());
            return Mono.error(new IllegalArgumentException("Product with ID " + product.getId() + " already exists"));
        }
        
        productList.add(product);
        logger.info("Successfully added product: {}", product.getName());
        
        return Mono.just(product)
                .delayElement(Duration.ofMillis(300));
    }
    
    /**
     * Update an existing product
     * 
     * @param id Product ID
     * @param updatedProduct Updated product data
     * @return Mono of updated Product
     */
    public Mono<Product> updateProduct(String id, Product updatedProduct) {
        logger.info("Updating product with ID: {}", id);
        
        return getProductById(id)
                .flatMap(existingProduct -> {
                    existingProduct.setName(updatedProduct.getName());
                    existingProduct.setDescription(updatedProduct.getDescription());
                    existingProduct.setPrice(updatedProduct.getPrice());
                    logger.info("Successfully updated product: {}", id);
                    return Mono.just(existingProduct);
                });
    }
    
    /**
     * Delete a product by ID
     * 
     * @param id Product ID
     * @return Mono of Void
     */
    public Mono<Void> deleteProduct(String id) {
        logger.info("Deleting product with ID: {}", id);
        
        return getProductById(id)
                .flatMap(product -> {
                    productList.remove(product);
                    logger.info("Successfully deleted product: {}", id);
                    return Mono.empty();
                });
    }
    
    /**
     * Search products by name (case-insensitive)
     * 
     * @param name Search keyword
     * @return Flux of matching products
     */
    public Flux<Product> searchProductsByName(String name) {
        logger.info("Searching products with name containing: {}", name);
        
        return Flux.fromIterable(productList)
                .filter(product -> product.getName().toLowerCase().contains(name.toLowerCase()))
                .delayElements(Duration.ofMillis(200))
                .doOnNext(product -> logger.debug("Found matching product: {}", product.getName()));
    }
    
    /**
     * Get products by price range
     * 
     * @param minPrice Minimum price
     * @param maxPrice Maximum price
     * @return Flux of products within price range
     */
    public Flux<Product> getProductsByPriceRange(Double minPrice, Double maxPrice) {
        logger.info("Fetching products in price range: {} - {}", minPrice, maxPrice);
        
        return Flux.fromIterable(productList)
                .filter(product -> product.getPrice() >= minPrice && product.getPrice() <= maxPrice)
                .delayElements(Duration.ofMillis(200));
    }
    
    /**
     * Get total count of products
     * 
     * @return Mono of Long count
     */
    public Mono<Long> getProductCount() {
        return Mono.just((long) productList.size())
                .doOnNext(count -> logger.info("Total products: {}", count));
    }
}