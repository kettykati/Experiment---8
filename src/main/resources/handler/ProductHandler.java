package com.example.reactivedemo.handler;

import com.example.reactivedemo.model.Product;
import com.example.reactivedemo.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

/**
 * Functional handler for Product operations
 * Alternative to @RestController annotation-based approach
 * Uses Spring WebFlux functional routing style
 * 
 * @author Your Name
 * @version 1.0
 */
@Component
public class ProductHandler {
    
    private static final Logger logger = LoggerFactory.getLogger(ProductHandler.class);
    
    @Autowired
    private ProductService productService;
    
    /**
     * Handle GET request for all products
     * Returns all products as JSON array
     * 
     * @param request ServerRequest
     * @return ServerResponse with Flux of products
     */
    public Mono<ServerResponse> getAllProducts(ServerRequest request) {
        logger.info("Functional Handler: GET all products");
        return ServerResponse
                .ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(productService.getAllProducts(), Product.class);
    }
    
    /**
     * Handle GET request for a single product by ID
     * 
     * @param request ServerRequest containing path variable 'id'
     * @return ServerResponse with product or 404
     */
    public Mono<ServerResponse> getProductById(ServerRequest request) {
        String id = request.pathVariable("id");
        logger.info("Functional Handler: GET product by ID: {}", id);
        
        return productService.getProductById(id)
                .flatMap(product -> ServerResponse
                        .ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(product))
                .switchIfEmpty(ServerResponse.notFound().build());
    }
    
    /**
     * Handle POST request to create a new product
     * 
     * @param request ServerRequest containing product in body
     * @return ServerResponse with created product
     */
    public Mono<ServerResponse> createProduct(ServerRequest request) {
        logger.info("Functional Handler: POST create product");
        
        Mono<Product> productMono = request.bodyToMono(Product.class);
        
        return productMono
                .flatMap(product -> productService.addProduct(product))
                .flatMap(createdProduct -> ServerResponse
                        .ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(createdProduct))
                .onErrorResume(e -> {
                    logger.error("Error creating product: {}", e.getMessage());
                    return ServerResponse
                            .badRequest()
                            .bodyValue("Error: " + e.getMessage());
                });
    }
    
    /**
     * Handle PUT request to update a product
     * 
     * @param request ServerRequest with product ID and updated data
     * @return ServerResponse with updated product
     */
    public Mono<ServerResponse> updateProduct(ServerRequest request) {
        String id = request.pathVariable("id");
        logger.info("Functional Handler: PUT update product: {}", id);
        
        Mono<Product> productMono = request.bodyToMono(Product.class);
        
        return productMono
                .flatMap(product -> productService.updateProduct(id, product))
                .flatMap(updatedProduct -> ServerResponse
                        .ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(updatedProduct))
                .switchIfEmpty(ServerResponse.notFound().build());
    }
    
    /**
     * Handle DELETE request to delete a product
     * 
     * @param request ServerRequest with product ID
     * @return ServerResponse with success message
     */
    public Mono<ServerResponse> deleteProduct(ServerRequest request) {
        String id = request.pathVariable("id");
        logger.info("Functional Handler: DELETE product: {}", id);
        
        return productService.deleteProduct(id)
                .flatMap(v -> ServerResponse
                        .ok()
                        .bodyValue("Product with ID " + id + " deleted successfully"))
                .switchIfEmpty(ServerResponse.notFound().build());
    }
    
    /**
     * Handle GET request to search products by name
     * 
     * @param request ServerRequest with 'name' query parameter
     * @return ServerResponse with matching products
     */
    public Mono<ServerResponse> searchProducts(ServerRequest request) {
        String name = request.queryParam("name").orElse("");
        logger.info("Functional Handler: SEARCH products with name: {}", name);
        
        return ServerResponse
                .ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(productService.searchProductsByName(name), Product.class);
    }
}