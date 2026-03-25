package org.example.employee.Service;

import org.example.employee.Entity.Employee;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface EmployeeService {
    public ResponseEntity<Employee> saveEmp(Employee employee);
    public ResponseEntity<List<Employee>> getAllEmp();
    public ResponseEntity<Employee> getEmpById(Long id);
}
