package com.example.ControllerAndServiceLayerTesting.Controller;

import com.example.ControllerAndServiceLayerTesting.Entity.Employee;
import com.example.ControllerAndServiceLayerTesting.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("employees")
public class EmployeeController {

    @Autowired
    EmployeeService employeeService;

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable("id") long id){
        try {
            Employee employee = employeeService.getEmployeeById(id);
            return ResponseEntity.ok(employee);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/department/{dept}")
    public ResponseEntity<List<Employee>> getEmployeeByDepartment(@PathVariable("dept") String dept){
        return new ResponseEntity<>(employeeService.getEmployeesByDepartment(dept),HttpStatus.OK);
    }
}
