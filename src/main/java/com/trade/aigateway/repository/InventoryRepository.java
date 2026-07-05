package com.trade.aigateway.repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.trade.aigateway.entity.Inventory;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {

    Optional<Inventory> findByProductCode(String productCode);
}

