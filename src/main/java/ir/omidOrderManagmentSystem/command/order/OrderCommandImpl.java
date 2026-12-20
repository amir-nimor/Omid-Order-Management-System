package ir.omidOrderManagmentSystem.command.order;

import ir.omidOrderManagmentSystem.dto.order.OrderDtoRequest;
import ir.omidOrderManagmentSystem.dto.order.OrderDtoResponse;
import ir.omidOrderManagmentSystem.exaption.EntityNotFounded;
import ir.omidOrderManagmentSystem.model.Customer;
import ir.omidOrderManagmentSystem.model.Order;
import ir.omidOrderManagmentSystem.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class OrderCommandImpl implements OrderCommand {


    private final CustomerRepository customerRepository;


    @Override
    public Order dtoToDao(OrderDtoRequest orderDtoRequest) {
        Order order = new Order();

        order.setTitle(orderDtoRequest.title());

        order.setDescription(orderDtoRequest.description());
        order.setOrderStatus(orderDtoRequest.orderStatus());
        order.setPrice(orderDtoRequest.price());
        order.setQuantity(orderDtoRequest.quantity());

        order.setCustomer(customerRepository.findById(orderDtoRequest.customer()).orElseThrow(
                () -> new EntityNotFounded("entity not founded")
        ));

        return order;
    }


    @Override
    public OrderDtoResponse daoToDto(Order order) {

        OrderDtoResponse orderDtoResponse = new OrderDtoResponse(
                order.getId(),
                order.getTitle(),
                order.getDescription(),
                order.getQuantity(),
                order.getPrice(),
                order.getOrderStatus(),
                order.getCustomer().getId()
        );

        return orderDtoResponse;
    }
}
