package com.example.ControllerAndServiceLayerTesting.ServiceTesting;

import com.example.ControllerAndServiceLayerTesting.Entity.Employee;
import com.example.ControllerAndServiceLayerTesting.Repository.EmployeeRepository;
import com.example.ControllerAndServiceLayerTesting.Service.EmployeeService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTesting {

    @Mock
    EmployeeRepository employeeRepository;

    @InjectMocks
    EmployeeService employeeService;

    @Test
    void getEmployeeById(){
        long id=1L;
        Employee existing=new Employee(1L,"Vamsi","IT");
        when(employeeRepository.findById(id)).thenReturn(Optional.of(existing));

        Employee result=employeeService.getEmployeeById(id);

        verify(employeeRepository).findById(id);

        Assertions.assertEquals("Vamsi",result.getName());
        Assertions.assertEquals("IT",result.getDepartment());
    }

    @Test
    void getEmployeeByInvalidId(){
        long invalidId=99L;
        when(employeeRepository.findById(invalidId)).thenReturn(Optional.empty());

        Assertions.assertThrows(IllegalArgumentException.class,
                ()->employeeService.getEmployeeById(invalidId));
    }

    @Test
    void getEmployeesByDepartment(){
        String dept="IT";
        List<Employee> existingEmployees= List.of(
                new Employee(1L,"Vamsi","IT"),
                new Employee(3L,"Peta","IT")
        );

        when(employeeRepository.findByDepartment(dept)).thenReturn(existingEmployees);

        List<Employee> result=employeeService.getEmployeesByDepartment(dept);
        verify(employeeRepository).findByDepartment(dept);

        Assertions.assertEquals(2, result.size());
        Assertions.assertEquals("Vamsi",result.get(0).getName());
        Assertions.assertEquals("Peta",result.get(1).getName());
    }
}
