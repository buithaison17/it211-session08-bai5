package com.restaurant.ex5.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StockOrderRequest {

    @Pattern(
            regexp = "^[A-Z]{3}$",
            message = "Mã chứng khoán phải gồm 3 ký tự in hoa"
    )
    private String stockCode;

    @Min(
            value = 100,
            message = "Khối lượng tối thiểu là 100"
    )
    private Integer quantity;

    @Positive(message = "Giá phải > 0")
    private Double price;

    private String orderType;
}