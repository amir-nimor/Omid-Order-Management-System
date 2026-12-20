package ir.omidOrderManagmentSystem.dto.client;

import ir.omidOrderManagmentSystem.model.Customer;
import ir.omidOrderManagmentSystem.model.Order;

import java.util.List;

public record ClientDtoRequest (

        String fullname,

        List<Long>customers,

        List<Long> orders

){
}
