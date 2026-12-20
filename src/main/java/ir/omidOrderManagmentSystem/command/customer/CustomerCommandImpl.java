package ir.omidOrderManagmentSystem.command.customer;

import ir.omidOrderManagmentSystem.dto.customer.CustomerDtoRequest;
import ir.omidOrderManagmentSystem.dto.customer.CustomerDtoResponse;
import ir.omidOrderManagmentSystem.model.Customer;
import ir.omidOrderManagmentSystem.model.Order;
import ir.omidOrderManagmentSystem.repository.OrderRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@AllArgsConstructor
public class CustomerCommandImpl implements CustomerCommand{


    private final OrderRepository orderRepository;

    @Override
    public Customer dtoToDao(CustomerDtoRequest customerDtoRequest) {
        Customer customer = new Customer();

        customer.setFullName(customerDtoRequest.fullName());
        customer.setPhonNumber(customerDtoRequest.phonNumber());


        List<Order> orders = new ArrayList<>();

        if (!customerDtoRequest.orders().isEmpty()){
            orders.addAll(orderRepository.findAllById(customerDtoRequest.orders()));
        }

        customer.setOrders(orders);

        return customer;
    }



    @Override
    public CustomerDtoResponse daoToDto(Customer customer) {


        CustomerDtoResponse customerDtoResponse = new CustomerDtoResponse(
                customer.getId(),
                customer.getFullName(),
                customer.getPhonNumber(),
                customer.getOrders().stream().map(o -> o.getId()).toList()
        );

        return customerDtoResponse;

    }


}
