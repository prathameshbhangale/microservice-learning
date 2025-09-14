package com.microservices.oreder_service.dto;

import com.microservices.oreder_service.model.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrderResponse {
    private String orderId;
    private String skuCode;
    private Integer quantity;
    private Double price;
    private String orderStatus;
    private String createdAt;
}
