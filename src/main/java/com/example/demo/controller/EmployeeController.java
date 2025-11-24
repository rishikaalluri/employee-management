package com.example.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.request.EmployeeCreateRequest;
import com.example.demo.dto.request.EmployeeCreateWithPhoneRequest;
import com.example.demo.dto.request.EmployeeUpdateDetailsRequest;
import com.example.demo.dto.request.EmployeeUpdatePhoneRequest;
import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;
import com.example.demo.service.SearchStrategy;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // 3. Create Employee (Name, Email)
    @PostMapping
    public ResponseEntity<Employee> createEmployee(@Valid @RequestBody EmployeeCreateRequest request) {
        Employee created = employeeService.createEmployee(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // 4. Create Employee (Name, Email, Phone)
    @PostMapping("/with-phone")
    public ResponseEntity<Employee> createEmployeeWithPhone(
            @Valid @RequestBody EmployeeCreateWithPhoneRequest request) {
        Employee created = employeeService.createEmployeeWithPhone(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // 5. Update Employee Details (Last Name, Phone, Address)
    @PutMapping("/details")
    public ResponseEntity<Employee> updateEmployeeDetails(
            @Valid @RequestBody EmployeeUpdateDetailsRequest request) {
        Employee updated = employeeService.updateEmployeeDetails(request);
        return ResponseEntity.ok(updated);
    }

    // 6. Update Employee Phone Only
    @PutMapping("/update-phone")
    public ResponseEntity<Employee> updateEmployeePhone(
            @Valid @RequestBody EmployeeUpdatePhoneRequest request) {
        Employee updated = employeeService.updateEmployeePhone(request);
        return ResponseEntity.ok(updated);
    }

    // 1. Fetch Employee Details by Email
    // One endpoint, but choose strategy via query param: ?strategy=jpa|hql|native
    @GetMapping("/email/{email}")
    public ResponseEntity<Employee> getEmployeeByEmail(
            @PathVariable String email,
            @RequestParam(name = "strategy", defaultValue = "jpa") String strategy) {

        SearchStrategy searchStrategy = SearchStrategy.fromString(strategy);
        Employee employee = employeeService.getEmployeeByEmail(email, searchStrategy);
        return ResponseEntity.ok(employee);
    }

    // 2. Fetch Employee Details by Name
    // Same idea: one endpoint, strategy selected by query param
    @GetMapping("/name/{name}")
    public ResponseEntity<List<Employee>> getEmployeesByName(
            @PathVariable String name,
            @RequestParam(name = "strategy", defaultValue = "jpa") String strategy) {

        SearchStrategy searchStrategy = SearchStrategy.fromString(strategy);
        List<Employee> employees = employeeService.getEmployeesByName(name, searchStrategy);
        return ResponseEntity.ok(employees);
    }

    // 7. Delete Employee by Email
    @DeleteMapping("/{email}")
    public ResponseEntity<String> deleteEmployee(@PathVariable String email) {
        employeeService.deleteEmployeeByEmail(email);
        return ResponseEntity.ok("Employee deleted successfully");
}

}
