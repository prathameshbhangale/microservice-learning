package com.microservices.product_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
@AllArgsConstructor
public class ProductRequest {
    String name;
    String description;
    double price;
    int quantity;
}
