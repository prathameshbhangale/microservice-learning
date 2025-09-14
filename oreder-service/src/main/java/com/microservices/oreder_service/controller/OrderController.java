package com.microservices.oreder_service.controller;


import com.microservices.oreder_service.dto.OrderRequest;
import com.microservices.oreder_service.dto.OrderResponse;
import com.microservices.oreder_service.model.OrderStatus;
import com.microservices.oreder_service.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

     @PostMapping
     public ResponseEntity<?> createOrder(
             @RequestBody OrderRequest orderRequest,
             @RequestHeader(value = "X-User", required = false) String user,
             @RequestHeader(value = "X-Email", required = false) String email
     ) {
         OrderResponse orderResponse = orderService.createOrder(orderRequest, user, email);

        return ResponseEntity.status(HttpStatus.CREATED).body(orderResponse);
     }

     @GetMapping("/{orderId}")
        public ResponseEntity<?> getOrderById(@PathVariable String orderId,
 @RequestHeader(value = "X-User", required = false) String user,
                                              @RequestHeader(value = "X-Email", required = false) String email
     ) {

         System.out.println(email);
        OrderResponse orderResponse = orderService.getOrderById(orderId);
        return ResponseEntity.ok(orderResponse);
     }

}
