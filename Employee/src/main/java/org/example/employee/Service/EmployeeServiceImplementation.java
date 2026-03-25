package org.example.employee.Service;

import org.example.employee.Entity.Address;
import org.example.employee.Entity.Employee;
import org.example.employee.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImplementation implements EmployeeService {

    @Autowired
    EmployeeRepository employeeRepository;

    @Autowired
    RestTemplate restTemplate;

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
        Employee employee = employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        Address address =  restTemplate.getForObject("http://localhost:8081/address/"+id, Address.class);
        employee.setAddress(address);
        System.out.println(address);
        employeeRepository.save(employee);
        return ResponseEntity.status(200).body(employee);
    }
}
