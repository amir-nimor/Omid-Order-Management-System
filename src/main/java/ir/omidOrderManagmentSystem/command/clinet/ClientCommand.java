package ir.omidOrderManagmentSystem.command.clinet;

import ir.omidOrderManagmentSystem.dto.client.ClientDtoRequest;
import ir.omidOrderManagmentSystem.dto.client.ClientDtoResponse;
import ir.omidOrderManagmentSystem.model.Client;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ClientCommand {

    Client dtoToDao (ClientDtoRequest clientDtoRequest);

    ClientDtoResponse daoToDto(Client client);
}
