package ir.omidOrderManagmentSystem.model;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
public class Client extends BaseModel<Integer>{

    private String fullname;


    private List<Customer> customers;

    private List<Order> orders;


}
