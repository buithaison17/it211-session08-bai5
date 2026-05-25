package com.restaurant.ex5.repository;

import com.restaurant.ex5.entity.StockOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockOrderRepository
        extends JpaRepository<StockOrder, Long> {
}