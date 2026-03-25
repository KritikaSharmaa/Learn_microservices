package org.example.address.Repository;

import org.example.address.Entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.GetMapping;

@Repository
public interface AddressRepository extends JpaRepository<Address,Long> {
    Address findByEmployeeId(Long employeeId);
}
