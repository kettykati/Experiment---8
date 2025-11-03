package com.example.reactivedemo.controller;

import com.example.reactivedemo.model.Product;
import com.example.reactivedemo.model.ApiResponse;
import com.example.reactivedemo.service.ProductService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * REST Controller for Product operations
 * Demonstrates Spring WebFlux reactive endpoints using Flux and Mono
 * 
 * @author Your Name
 * @version 1.0
 */
@RestController
@RequestMapping("/products")
@CrossOrigin(origins = "*")
public class ProductController {
    
    private static final Logger logger = LoggerFactory.getLogger(ProductController.class);
    
    @Autowired
    private ProductService productService;
    
    /**
     * Get all products
     * Uses Flux to return multiple products reactively
     * 
     * Endpoint: GET /products
     * Response: JSON array of products
     */
    @GetMapping
    public Flux<Product> getAllProducts() {
        logger.info("REST API: GET /products - Fetching all products");
        return productService.getAllProducts();
    }
    
    /**
     * Get a single product by ID
     * Uses Mono to return a single product
     * 
     * Endpoint: GET /products/{id}
     * Response: JSON object of product or 404 if not found
     */
    @GetMapping("/{id}")
    public Mono<ResponseEntity<Product>> getProductById(@PathVariable String id) {
        logger.info("REST API: GET /products/{} - Fetching product by ID", id);
        return productService.getProductById(id)
                .map(product -> ResponseEntity.ok(product))
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }
    
    /**
     * Stream all products using Server-Sent Events (SSE)
     * Products are streamed one by one with delay
     * 
     * Endpoint: GET /products/stream
     * Response: text/event-stream
     */
    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<Product> streamAllProducts() {
        logger.info("REST API: GET /products/stream - Streaming products via SSE");
        return productService.getAllProducts();
    }
    
    /**
     * Create a new product
     * Uses Mono to handle the creation reactively
     * 
     * Endpoint: POST /products
     * Request Body: JSON object with product details
     * Response: Created product with 201 status
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<ResponseEntity<Product>> createProduct(@Valid @RequestBody Product product) {
        logger.info("REST API: POST /products - Creating new product: {}", product.getName());
        return productService.addProduct(product)
                .map(createdProduct -> ResponseEntity.status(HttpStatus.CREATED).body(createdProduct))
                .onErrorResume(e -> {
                    logger.error("Error creating product: {}", e.getMessage());
                    return Mono.just(ResponseEntity.badRequest().build());
                });
    }
    
    /**
     * Update an existing product
     * 
     * Endpoint: PUT /products/{id}
     * Request Body: JSON object with updated product details
     * Response: Updated product
     */
    @PutMapping("/{id}")
    public Mono<ResponseEntity<Product>> updateProduct(
            @PathVariable String id, 
            @Valid @RequestBody Product product) {
        logger.info("REST API: PUT /products/{} - Updating product", id);
        return productService.updateProduct(id, product)
                .map(updatedProduct -> ResponseEntity.ok(updatedProduct))
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }
    
    /**
     * Delete a product
     * 
     * Endpoint: DELETE /products/{id}
     * Response: 204 No Content on success
     */
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteProduct(@PathVariable String id) {
        logger.info("REST API: DELETE /products/{} - Deleting product", id);
        return productService.deleteProduct(id)
                .then(Mono.just(ResponseEntity.noContent().<Void>build()))
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }
    
    /**
     * Search products by name
     * 
     * Endpoint: GET /products/search?name=keyword
     * Response: Flux of matching products
     */
    @GetMapping("/search")
    public Flux<Product> searchProducts(@RequestParam String name) {
        logger.info("REST API: GET /products/search?name={} - Searching products", name);
        return productService.searchProductsByName(name);
    }
    
    /**
     * Get products by price range
     * 
     * Endpoint: GET /products/price-range?min=1000&max=50000
     * Response: Flux of products within range
     */
    @GetMapping("/price-range")
    public Flux<Product> getProductsByPriceRange(
            @RequestParam Double min,
            @RequestParam Double max) {
        logger.info("REST API: GET /products/price-range - Min: {}, Max: {}", min, max);
        return productService.getProductsByPriceRange(min, max);
    }
    
    /**
     * Get total count of products
     * 
     * Endpoint: GET /products/count
     * Response: Number of products
     */
    @GetMapping("/count")
    public Mono<ResponseEntity<ApiResponse<Long>>> getProductCount() {
        logger.info("REST API: GET /products/count - Getting product count");
        return productService.getProductCount()
                .map(count -> ResponseEntity.ok(ApiResponse.success("Total products", count)));
    }
}