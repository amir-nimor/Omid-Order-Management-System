package ir.omidOrderManagmentSystem.dto.customer;

import ir.omidOrderManagmentSystem.model.Order;

import java.util.List;

public record CustomerDtoResponse (

        Integer id,

        String fullName,

        String phonNumber,

        List<Order> orders
){
}
