package com.microservices.product_service.service;


import com.microservices.product_service.dto.ProductRequest;
import com.microservices.product_service.dto.ProductResponse;
import com.microservices.product_service.mappers.ProductMapper;
import com.microservices.product_service.model.Product;
import com.microservices.product_service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductResponse createProduct(ProductRequest product) {
        Product productToSave = Product.builder()
                        .name(product.getName())
                        .description(product.getDescription())
                        .price(product.getPrice())
                        .quantity(product.getQuantity())
                        .build();

        log.info("Creating product with name: {}, description: {}, price: {}, quantity: {}", product.getName(), product.getDescription(), product.getPrice(), product.getQuantity());

        Product productSaved = productRepository.save(productToSave);

        log.info("Product created successfully with ID: {}", productToSave.getId());

        return productMapper.todto(productSaved);
    }

    public List<ProductResponse> getAllProducts() {

        log.info("Fetching all products from the database");

        List<Product> products = productRepository.findAll();

        log.info("Total products fetched: {}", products.size());

       return productMapper.toDtos(products);
    }

    public ProductResponse getProductById(String id) {
        log.info("Fetching product with ID: {}", id);
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with ID: " + id));
        return productMapper.todto(product);
    }

}
