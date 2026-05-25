package com.restaurant.ex5.aspect;

import com.restaurant.ex5.dto.StockOrderRequest;
import com.restaurant.ex5.entity.AccountBalance;
import com.restaurant.ex5.exception.InsufficientFundsException;
import com.restaurant.ex5.repository.AccountBalanceRepository;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(3)
public class BalanceValidationAspect {

    private final AccountBalanceRepository repository;

    public BalanceValidationAspect(
            AccountBalanceRepository repository
    ) {
        this.repository = repository;
    }

    @Before(
            value = "execution(* com.restaurant.ex5.service.PlaceOrderService.placeOrder(..)) && args(username, request)",
            argNames = "username,request"
    )
    public void validateBalance(
            String username,
            StockOrderRequest request
    ) {

        AccountBalance balance = repository.findById(username)
                .orElseThrow(() ->
                        new InsufficientFundsException(
                                "Không tìm thấy tài khoản"
                        )
                );

        double total =
                request.getQuantity() * request.getPrice();

        if (balance.getCashAvailable() < total) {

            throw new InsufficientFundsException(
                    "Số dư không đủ"
            );
        }
    }
}