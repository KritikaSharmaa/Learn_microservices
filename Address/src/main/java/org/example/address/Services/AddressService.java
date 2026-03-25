package org.example.address.Services;

import org.example.address.Entity.Address;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface AddressService {
    public ResponseEntity<Address> addAddress(Address addBody);
    public ResponseEntity<List<Address>> getAllAddress();
    public ResponseEntity<Address> getAddressEmployeeId(Long employeeId);
}
