package com.example.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.entity.Employee;

public interface EmployeeRepository
        extends JpaRepository<Employee, Long>, JpaSpecificationExecutor<Employee> {

    // Simple derived methods
    Optional<Employee> findByEmail(String email);

    List<Employee> findByName(String name);

    boolean existsByEmail(String email);

    void deleteByEmail(String email);

    // HQL queries
    @Query("SELECT e FROM Employee e WHERE e.email = :email")
    Optional<Employee> findByEmailHql(@Param("email") String email);

    @Query("SELECT e FROM Employee e WHERE e.name = :name")
    List<Employee> findByNameHql(@Param("name") String name);

    // Native SQL queries
    @Query(value = "SELECT * FROM employees e WHERE e.email = :email", nativeQuery = true)
    Optional<Employee> findByEmailNative(@Param("email") String email);

    @Query(value = "SELECT * FROM employees e WHERE e.name = :name", nativeQuery = true)
    List<Employee> findByNameNative(@Param("name") String name);
}
