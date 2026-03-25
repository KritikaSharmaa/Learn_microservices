package org.example.employee.Entity;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Data
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    Long empID;
    String name;
    String email;
    @OneToOne(cascade = CascadeType.ALL)
    Address address;
}
