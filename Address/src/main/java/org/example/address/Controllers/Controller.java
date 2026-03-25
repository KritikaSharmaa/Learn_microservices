package org.example.address.Controllers;

import org.example.address.Entity.Address;
import org.example.address.Services.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/address")
public class Controller {

    @Autowired
    AddressService addressService;

    @PostMapping
    public ResponseEntity<Address> addAddress(@RequestBody Address addBody) {
        return addressService.addAddress(addBody);
    }

    @GetMapping
    public ResponseEntity<List<Address>> getAllAddress(){
        return addressService.getAllAddress();
    }

    @GetMapping("/{employeeId}")
    public ResponseEntity<Address> getAddressEmployeeId(@PathVariable("employeeId") Long employeeId){
        return addressService.getAddressEmployeeId(employeeId);
    }
}
