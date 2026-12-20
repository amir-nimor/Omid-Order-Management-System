package ir.omidOrderManagmentSystem.command.clinet;

import ir.omidOrderManagmentSystem.dto.client.ClientDtoRequest;
import ir.omidOrderManagmentSystem.dto.client.ClientDtoResponse;
import ir.omidOrderManagmentSystem.model.Client;
import ir.omidOrderManagmentSystem.model.Customer;
import ir.omidOrderManagmentSystem.model.Order;
import ir.omidOrderManagmentSystem.repository.CustomerRepository;
import ir.omidOrderManagmentSystem.repository.OrderRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@AllArgsConstructor
public class ClientCommandImpl implements ClientCommand{

    private final CustomerRepository customerRepository;
    private final OrderRepository orderRepository;

    @Override
    public Client dtoToDao(ClientDtoRequest clientDtoRequest) {
        Client client = new Client();

        client.setFullname(clientDtoRequest.fullname());

        List<Customer> customers = new ArrayList<>();
        if (!clientDtoRequest.customers().isEmpty()){
            customers.addAll(customerRepository.findAllById(clientDtoRequest.customers()));
        }
        client.setCustomers(customers);


        List<Order> orders = new ArrayList<>();
        if (!clientDtoRequest.orders().isEmpty()){
            orders.addAll(orderRepository.findAllById(clientDtoRequest.orders()));
        }
        client.setOrders(orders);


        return client;

    }

    @Override
    public ClientDtoResponse daoToDto(Client client) {
        ClientDtoResponse clientDtoResponse = new ClientDtoResponse(
                client.getId(),
                client.getFullname(),
                client.getCustomers().stream().map(c -> c.getId()).toList(),
                client.getOrders().stream().map(o -> o.getId()).toList()
        );

        return clientDtoResponse;
    }
}
