package com.example.demo.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.request.EmployeeCreateRequest;
import com.example.demo.dto.request.EmployeeCreateWithPhoneRequest;
import com.example.demo.dto.request.EmployeeUpdateDetailsRequest;
import com.example.demo.dto.request.EmployeeUpdatePhoneRequest;
import com.example.demo.entity.Employee;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.service.EmployeeService;
import com.example.demo.service.SearchStrategy;
import com.example.demo.specification.EmployeeSpecification;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // ---------------- CREATE -------------------

    @Transactional
    @Override
    public Employee createEmployee(EmployeeCreateRequest request) {
        Employee employee = new Employee();
        employee.setName(request.getName());
        employee.setEmail(request.getEmail());
        return employeeRepository.save(employee);
    }

    @Transactional
    @Override
    public Employee createEmployeeWithPhone(EmployeeCreateWithPhoneRequest request) {
        Employee employee = new Employee();
        employee.setName(request.getName());
        employee.setEmail(request.getEmail());
        employee.setPhone(request.getPhone());
        return employeeRepository.save(employee);
    }

    // ---------------- UPDATE FULL DETAILS -------------------

    @Transactional
    @Override
    public Employee updateEmployeeDetails(EmployeeUpdateDetailsRequest request) {
        Employee employee = employeeRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found with email: " + request.getEmail()));

        employee.setLastName(request.getLastName());
        employee.setPhone(request.getPhone());
        employee.setAddress(request.getAddress());

        return employeeRepository.save(employee);
    }

    // ---------------- UPDATE PHONE ONLY -------------------

    @Transactional
    @Override
    public Employee updateEmployeePhone(EmployeeUpdatePhoneRequest request) {
        Employee employee = employeeRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found with email: " + request.getEmail()));

        employee.setPhone(request.getPhone());
        return employeeRepository.save(employee);
    }

    // ---------------- DELETE EMPLOYEE -------------------

    @Transactional
    @Override
    public void deleteEmployeeByEmail(String email) {
        if (!employeeRepository.existsByEmail(email)) {
            throw new ResourceNotFoundException("Employee not found with email: " + email);
        }
        employeeRepository.deleteByEmail(email);
    }

    // ---------------- FETCH EMPLOYEE BY EMAIL WITH STRATEGY -------------------

    @Override
    public Employee getEmployeeByEmail(String email) {
        return getEmployeeByEmail(email, SearchStrategy.JPA_SPEC);
    }

    @Override
    public Employee getEmployeeByEmail(String email, SearchStrategy strategy) {

        switch (strategy) {

            case HQL:
                return employeeRepository.findByEmailHql(email)
                        .orElseThrow(() -> new ResourceNotFoundException("Employee not found with email: " + email));

            case NATIVE_SQL:
                return employeeRepository.findByEmailNative(email)
                        .orElseThrow(() -> new ResourceNotFoundException("Employee not found with email: " + email));

            case JPA_SPEC:
            default:
                return employeeRepository.findOne(EmployeeSpecification.hasEmail(email))
                        .orElseThrow(() -> new ResourceNotFoundException("Employee not found with email: " + email));
        }
    }

    // ---------------- FETCH EMPLOYEE BY NAME WITH STRATEGY -------------------

    @Override
    public List<Employee> getEmployeesByName(String name) {
        return getEmployeesByName(name, SearchStrategy.JPA_SPEC);
    }

    @Override
    public List<Employee> getEmployeesByName(String name, SearchStrategy strategy) {

        List<Employee> employees;

        switch (strategy) {

            case HQL:
                employees = employeeRepository.findByNameHql(name);
                break;

            case NATIVE_SQL:
                employees = employeeRepository.findByNameNative(name);
                break;

            case JPA_SPEC:
            default:
                employees = employeeRepository.findAll(EmployeeSpecification.hasName(name));
                break;
        }

        if (employees == null || employees.isEmpty()) {
            throw new ResourceNotFoundException("No employees found with name: " + name);
        }

        return employees;
    }
}
