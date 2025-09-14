package com.microservices.oreder_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderRequest {
    private String skuCode;
    private Integer quantity;
    private Double price; // Changed from BigDecimal to Double for simplicity
}
