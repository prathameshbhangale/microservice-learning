package com.microservices.oreder_service.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "inventory-service")
public interface InventoryClient {

    @GetMapping("/api/inventory")
    boolean isnStock(@RequestParam("skuCode") String skuCode,@RequestParam("quantity") Integer quantity);

}
