package ir.omidOrderManagmentSystem.dto.order;

import ir.omidOrderManagmentSystem.enums.OrderStatus;
import ir.omidOrderManagmentSystem.model.Customer;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;

import java.math.BigDecimal;

public record OrderDtoRequest(

        String title,

        String description,

        Integer quantity,

        BigDecimal price,

        OrderStatus orderStatus,

        Integer customer


        ) {
}
