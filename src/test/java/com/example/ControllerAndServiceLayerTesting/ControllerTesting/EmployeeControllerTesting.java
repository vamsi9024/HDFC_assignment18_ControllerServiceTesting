package com.example.ControllerAndServiceLayerTesting.ControllerTesting;

import com.example.ControllerAndServiceLayerTesting.Controller.EmployeeController;
import com.example.ControllerAndServiceLayerTesting.Entity.Employee;
import com.example.ControllerAndServiceLayerTesting.Service.EmployeeService;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest(EmployeeController.class)
public class EmployeeControllerTesting {

    @Autowired
   private MockMvc mockMvc;

    @MockitoBean
    private EmployeeService employeeService;

    private Employee testEmployee;
    private List<Employee> testEmployees;

    @BeforeEach
    void setUp() {

        testEmployees = Arrays.asList(
                new Employee(1L, "Vamsi", "IT"),
                new Employee(2L, "Jane Smith", "IT")
        );
    }


    @Test
    void getEmployeesById() throws Exception {
        long validId=1L;
        Employee existingEmployee=new Employee(1L,"Vamsi","IT");

        when(employeeService.getEmployeeById(1L)).thenReturn(existingEmployee);

        mockMvc.perform(get("/employees/1"))
                .andExpect( status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("Vamsi"))
                .andExpect(jsonPath("$.department").value("IT"));

    }

    @Test
    void getEmployeeById_NotFound_ReturnsError() throws Exception {
        long invalidId=99L;
        when(employeeService.getEmployeeById(invalidId))
                .thenThrow(new IllegalArgumentException("Employee Not found with id "+invalidId));

        mockMvc.perform(get("/employees/{id}",invalidId)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());

        verify(employeeService, times(1)).getEmployeeById(invalidId);
    }

    @Test
    void getEmployeesByDepartment() throws Exception {

        String dept="IT";
        when(employeeService.getEmployeesByDepartment(dept)).thenReturn(testEmployees);

        mockMvc.perform(get("/employees/department/{dept}",dept)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(testEmployees.get(0).getId()))
                .andExpect(jsonPath("$[0].name").value(testEmployees.get(0).getName()))
                .andExpect(jsonPath("$[0].department").value(testEmployees.get(0).getDepartment()))
                .andExpect(jsonPath("$[1].id").value(testEmployees.get(1).getId()))
                .andExpect(jsonPath("$[1].name").value(testEmployees.get(1).getName()))
                .andExpect(jsonPath("$[1].department").value(testEmployees.get(1).getDepartment()));



    }




}
