package com.example.demo.specification;

import org.springframework.data.jpa.domain.Specification;

import com.example.demo.entity.Employee;

public class EmployeeSpecification {

    public static Specification<Employee> hasEmail(String email) {
        return (root, query, cb) -> cb.equal(root.get("email"), email);
    }

    public static Specification<Employee> hasName(String name) {
        return (root, query, cb) -> cb.equal(root.get("name"), name);
    }
}
