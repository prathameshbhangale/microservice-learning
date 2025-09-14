package com.microservice.inventory_service.repository;

import com.microservice.inventory_service.model.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, UUID> {

    boolean existsBySkuCodeAndQuantityGreaterThan(String skuCode, Integer quantity);
}
