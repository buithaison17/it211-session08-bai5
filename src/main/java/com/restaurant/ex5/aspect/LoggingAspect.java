package com.restaurant.ex5.aspect;

import com.restaurant.ex5.dto.StockOrderRequest;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(1)
public class LoggingAspect {

    @Before(
            value = "execution(* com.restaurant.ex5.service.PlaceOrderService.placeOrder(..)) && args(username, request)",
            argNames = "joinPoint,username,request"
    )
    public void logOrder(
            JoinPoint joinPoint,
            String username,
            StockOrderRequest request
    ) {

        System.out.println("===== ORDER LOG =====");

        System.out.println("User: " + username);

        System.out.println("Stock: " + request.getStockCode());

        System.out.println("Quantity: " + request.getQuantity());

        System.out.println("=====================");
    }
}