package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.request.EmployeeCreateRequest;
import com.example.demo.dto.request.EmployeeCreateWithPhoneRequest;
import com.example.demo.dto.request.EmployeeUpdateDetailsRequest;
import com.example.demo.dto.request.EmployeeUpdatePhoneRequest;
import com.example.demo.entity.Employee;

public interface EmployeeService {

    Employee createEmployee(EmployeeCreateRequest request);

    Employee createEmployeeWithPhone(EmployeeCreateWithPhoneRequest request);

    Employee updateEmployeeDetails(EmployeeUpdateDetailsRequest request);

    Employee updateEmployeePhone(EmployeeUpdatePhoneRequest request);

    void deleteEmployeeByEmail(String email);

    Employee getEmployeeByEmail(String email);

    Employee getEmployeeByEmail(String email, SearchStrategy strategy);

    List<Employee> getEmployeesByName(String name);

    List<Employee> getEmployeesByName(String name, SearchStrategy strategy);
}
