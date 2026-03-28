package org.example.address.Services;

import org.example.address.Entity.Address;
import org.example.address.Repository.AddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressServiceImplementation implements AddressService {

    @Autowired
    AddressRepository addressRepository;

    @Override
    public ResponseEntity<Address> addAddress(Address addBody) {
        Address newAddress = addressRepository.save(addBody);
        return ResponseEntity.ok(newAddress);
    }

    @Override
    public ResponseEntity<List<Address>> getAllAddress() {
        List<Address> addresses = addressRepository.findAll();
        return ResponseEntity.ok(addresses);
    }

    @Override
    public ResponseEntity<Address> getAddressEmployeeId(Long employeeId) {
        System.out.println("Address fetched from this server");
        Address address = addressRepository.findByEmployeeId(employeeId);
        return ResponseEntity.ok(address);
    }
}
