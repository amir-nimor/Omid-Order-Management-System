package ir.omidOrderManagmentSystem.command.order;


import ir.omidOrderManagmentSystem.dto.order.OrderDtoRequest;
import ir.omidOrderManagmentSystem.dto.order.OrderDtoResponse;
import ir.omidOrderManagmentSystem.model.Order;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderCommand {


    Order dtoToDao (OrderDtoRequest orderDtoRequest);

    OrderDtoResponse daoToDto(Order order);

}
