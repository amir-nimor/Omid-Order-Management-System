package ir.omidOrderManagmentSystem.command.customer;


import ir.omidOrderManagmentSystem.dto.customer.CustomerDtoRequest;
import ir.omidOrderManagmentSystem.dto.customer.CustomerDtoResponse;
import ir.omidOrderManagmentSystem.model.Customer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerCommand {

    Customer dtoToDao (CustomerDtoRequest customerDtoRequest);

    CustomerDtoResponse daoToDto(Customer customer);
}
