package com.restaurant.ex5.aspect;

import com.restaurant.ex5.exception.MarketClosedException;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.LocalTime;

@Aspect
@Component
@Order(2)
public class TradingTimeAspect {

    @Before(
            "execution(* com.restaurant.ex5.service.PlaceOrderService.placeOrder(..))"
    )
    public void checkTradingTime() {

        LocalTime now = LocalTime.now();

        LocalTime open = LocalTime.of(9, 0);

        LocalTime close = LocalTime.of(15, 0);

        if (now.isBefore(open) || now.isAfter(close)) {

            throw new MarketClosedException(
                    "Thị trường đã đóng cửa"
            );
        }
    }
}