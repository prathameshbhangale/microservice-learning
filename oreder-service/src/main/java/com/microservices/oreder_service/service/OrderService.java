package com.microservices.oreder_service.service;

import com.microservices.oreder_service.clients.InventoryClient;
import com.microservices.oreder_service.dto.OrderRequest;
import com.microservices.oreder_service.dto.OrderResponse;
import com.microservices.oreder_service.mappers.OrderMapper;
import com.microservices.oreder_service.model.Order;
import com.microservices.oreder_service.model.OrderStatus;
import com.microservices.oreder_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.example.dto.OrderPlaceEvent;
import org.hibernate.type.OrderedMapType;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final KafkaTemplate<String, OrderPlaceEvent> kafkaProducer;
    private final InventoryClient inventoryClient;

    public OrderResponse createOrder(OrderRequest orderRequest,String username, String email) {
        // Map OrderRequest to Order entity
        // check avability of the product in inventory
        boolean isAvailable  = inventoryClient.isnStock(orderRequest.getSkuCode(), orderRequest.getQuantity());
        if( !isAvailable ) {
            throw new RuntimeException("Product is not in stock");
        }

        Order order = orderMapper.toEntity(orderRequest);
        if (order.getOrderStatus() == null) {
            order.setOrderStatus(OrderStatus.PENDING);
        }
        Order savedOrder = orderRepository.save(order);

        OrderPlaceEvent eventMessage = OrderPlaceEvent.builder()
                .id(savedOrder.getId())
                .email(email)
                .username(username)
                .build();


        kafkaProducer.send("order-place-topic", eventMessage);

        return orderMapper.toDto(savedOrder);
    }

    public OrderResponse getOrderById(String orderId) {
        Order order = orderRepository.findById(UUID.fromString(orderId))
                .orElseThrow(() -> new RuntimeException("Order not found"));

        return orderMapper.toDto(order);
    }

}
