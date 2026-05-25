package com.restaurant.ex5.service;

import com.restaurant.ex5.dto.StockOrderRequest;
import com.restaurant.ex5.entity.StockOrder;
import com.restaurant.ex5.exception.MarginViolationException;
import com.restaurant.ex5.repository.StockOrderRepository;
import org.springframework.stereotype.Service;

@Service
public class PlaceOrderService {

    private final StockOrderRepository repository;

    public PlaceOrderService(
            StockOrderRepository repository
    ) {
        this.repository = repository;
    }

    public StockOrder placeOrder(
            String username,
            StockOrderRequest request
    ) {

        double referencePrice = 100.0;

        double diff =
                Math.abs(request.getPrice() - referencePrice)
                        / referencePrice;

        if (diff > 0.07) {

            throw new MarginViolationException(
                    "Giá đặt vượt quá biên độ 7%"
            );
        }

        StockOrder order = new StockOrder();

        order.setStockCode(request.getStockCode());

        order.setQuantity(request.getQuantity());

        order.setPrice(request.getPrice());

        order.setOrderType(request.getOrderType());

        return repository.save(order);
    }
}