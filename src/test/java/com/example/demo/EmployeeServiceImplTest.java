package com.example.demo.service;

import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.demo.dto.request.EmployeeCreateWithPhoneRequest;
import com.example.demo.dto.request.EmployeeUpdatePhoneRequest;
import com.example.demo.entity.Employee;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.repository.EmployeeSpecifications;
import com.example.demo.service.impl.EmployeeServiceImpl;

class EmployeeServiceImplTest {

    private EmployeeRepository employeeRepository;
    private EmployeeServiceImpl employeeService;

    @BeforeEach
    void setUp() {
        employeeRepository = mock(EmployeeRepository.class);
        employeeService = new EmployeeServiceImpl(employeeRepository);
    }

    @Test
    void createEmployeeWithPhone_success() {
        EmployeeCreateWithPhoneRequest request =
                new EmployeeCreateWithPhoneRequest("John", "john@example.com", "9999999999");

        Employee saved = new Employee();
        saved.setId(1L);
        saved.setName("John");
        saved.setEmail("john@example.com");
        saved.setPhone("9999999999");

        when(employeeRepository.save(ArgumentMatchers.any(Employee.class))).thenReturn(saved);

        Employee result = employeeService.createEmployeeWithPhone(request);

        assertNotNull(result.getId());
        assertEquals("John", result.getName());
        assertEquals("john@example.com", result.getEmail());
        assertEquals("9999999999", result.getPhone());
        verify(employeeRepository, times(1)).save(ArgumentMatchers.any(Employee.class));
    }

    @Test
    void updateEmployeePhone_success() {
        EmployeeUpdatePhoneRequest request =
                new EmployeeUpdatePhoneRequest("john@example.com", "8888888888");

        Employee existing = new Employee();
        existing.setId(1L);
        existing.setEmail("john@example.com");
        existing.setPhone("9999999999");

        when(employeeRepository.findByEmail("john@example.com")).thenReturn(Optional.of(existing));
        when(employeeRepository.save(existing)).thenReturn(existing);

        Employee result = employeeService.updateEmployeePhone(request);

        assertEquals("8888888888", result.getPhone());
        verify(employeeRepository).save(existing);
    }

    @Test
    void updateEmployeePhone_notFound() {
        EmployeeUpdatePhoneRequest request =
                new EmployeeUpdatePhoneRequest("missing@example.com", "8888888888");

        when(employeeRepository.findByEmail("missing@example.com")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> employeeService.updateEmployeePhone(request));
    }

    @Test
    void getEmployeesByName_throwsWhenEmpty() {
        when(employeeRepository.findAll(EmployeeSpecifications.hasName("John")))
                .thenReturn(Collections.emptyList());

        assertThrows(ResourceNotFoundException.class,
                () -> employeeService.getEmployeesByName("John", SearchStrategy.JPA_SPEC));
    }
}
