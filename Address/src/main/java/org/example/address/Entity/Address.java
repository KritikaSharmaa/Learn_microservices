package org.example.address.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Address {
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private Long id;
    private String address;
    private Long employeeId;
}
