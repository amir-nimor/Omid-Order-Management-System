package ir.omidOrderManagmentSystem.dto.client;

import java.util.List;

public record ClientDtoResponse (

        Integer id,

        String fullname,

        List<Long> customers,

        List<Long> orders
){
}
