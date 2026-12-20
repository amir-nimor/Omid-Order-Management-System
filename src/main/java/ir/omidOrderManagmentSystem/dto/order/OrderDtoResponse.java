package ir.omidOrderManagmentSystem.dto.order;

import ir.omidOrderManagmentSystem.enums.OrderStatus;

import java.math.BigDecimal;

public record OrderDtoResponse (

        Long id,

        String title,

        String description,

        Integer quantity,

        BigDecimal price,

        OrderStatus orderStatus,

        Integer customer
){
}
