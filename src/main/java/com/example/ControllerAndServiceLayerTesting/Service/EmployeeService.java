package com.example.ControllerAndServiceLayerTesting.Service;

import com.example.ControllerAndServiceLayerTesting.Entity.Employee;
import com.example.ControllerAndServiceLayerTesting.Repository.EmployeeRepository;
import com.example.ControllerAndServiceLayerTesting.exception.EmployeeNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepository employeeRepository;

    public Employee getEmployeeById(long id){
        return employeeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found with id " + id));
    }

    public List<Employee> getEmployeesByDepartment(String department){
        return employeeRepository.findByDepartment(department);
    }
}
