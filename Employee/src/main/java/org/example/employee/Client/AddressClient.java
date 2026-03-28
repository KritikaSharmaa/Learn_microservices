package org.example.employee.Client;

import org.example.employee.Entity.Address;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "address-service")
public interface AddressClient {
    @GetMapping("/address/{employeeId}")
    ResponseEntity<Address> getAddressEmployeeId(@PathVariable("employeeId") Long employeeId);
}
