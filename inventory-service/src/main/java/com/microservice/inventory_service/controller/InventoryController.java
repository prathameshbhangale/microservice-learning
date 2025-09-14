package com.microservice.inventory_service.controller;


import com.microservice.inventory_service.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @GetMapping
    public ResponseEntity<?> isnStock(@RequestParam String skuCode, @RequestParam Integer quantity) {
        boolean isInStock = inventoryService.isInStock(skuCode, quantity);
        return ResponseEntity.ok(isInStock);
    }
}
