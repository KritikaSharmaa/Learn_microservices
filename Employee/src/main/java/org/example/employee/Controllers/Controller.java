package org.example.employee.Controllers;

import org.example.employee.Entity.Employee;
import org.example.employee.Service.EmployeeService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/emp")
public class Controller {

    @Autowired
    EmployeeService employeeService;

    @PostMapping()
    public ResponseEntity<Employee> postEmp(@RequestBody Employee employee){
        return employeeService.saveEmp(employee);
    }

    @GetMapping()
    public ResponseEntity<List<Employee>> getAll() {
        return employeeService.getAllEmp();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmpById(@PathVariable Long id) {
        return employeeService.getEmpById(id);
    }

}
