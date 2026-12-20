package ir.omidOrderManagmentSystem.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.time.LocalDateTime;

@MappedSuperclass
@Getter
@Setter
public class BaseModel <ID extends Number>{

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private ID id;


    private LocalDateTime createAt;
}
