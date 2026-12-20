package ir.omidOrderManagmentSystem.dto.customer;

import ir.omidOrderManagmentSystem.model.Order;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;

import java.util.List;

public record CustomerDtoRequest(

        String fullName,

        String phonNumber,

        List<Order> orders

) {
}
