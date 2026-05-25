package com.restaurant.ex5.controller;

import com.restaurant.ex5.dto.StockOrderRequest;
import com.restaurant.ex5.entity.StockOrder;
import com.restaurant.ex5.service.PlaceOrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final PlaceOrderService service;

    public OrderController(
            PlaceOrderService service
    ) {
        this.service = service;
    }

    @PostMapping("/place")
    public ResponseEntity<?> placeOrder(

            @RequestHeader("X-User")
            String username,

            @Valid
            @RequestBody
            StockOrderRequest request
    ) {

        if (request.getQuantity() % 100 != 0) {

            return ResponseEntity.badRequest()
                    .body("Khối lượng phải là bội số của 100");
        }

        StockOrder order =
                service.placeOrder(username, request);

        return new ResponseEntity<>(
                order,
                HttpStatus.CREATED
        );
    }
}