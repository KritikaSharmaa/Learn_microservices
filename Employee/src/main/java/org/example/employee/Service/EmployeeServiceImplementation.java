package org.example.employee.Service;

import org.example.employee.Client.AddressClient;
import org.example.employee.Entity.Address;
import org.example.employee.Entity.Employee;
import org.example.employee.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImplementation implements EmployeeService {

    @Autowired
    EmployeeRepository employeeRepository;

    @Autowired
    AddressClient addressClient;

    @Override
    public ResponseEntity<Employee> saveEmp(Employee employee) {

        Employee saved = employeeRepository.save(employee);
        return ResponseEntity.status(200).body(saved);
    }

    @Override
    public ResponseEntity<List<Employee>> getAllEmp() {
        List<Employee> employeesList = employeeRepository.findAll();
        return ResponseEntity.status(200).body(employeesList);
    }

    @Override
    public ResponseEntity<Employee> getEmpById(Long id) {
        Employee employee = employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee Not Found"));
        Address addresses = addressClient.getAddressEmployeeId(id).getBody();
        employee.setAddress(addresses);
        return ResponseEntity.status(200).body(employee);
    }

}
