package com.example.demo.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import com.example.demo.dto.request.EmployeeCreateWithPhoneRequest;
import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class EmployeeControllerIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Test
    void createAndFetchEmployeeByEmail_usingJpaSpec() {
        EmployeeCreateWithPhoneRequest request =
                new EmployeeCreateWithPhoneRequest("John", "john@example.com", "9999999999");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<EmployeeCreateWithPhoneRequest> entity = new HttpEntity<>(request, headers);

        ResponseEntity<Employee> createResponse = restTemplate
                .postForEntity("/api/employees/with-phone", entity, Employee.class);

        assertEquals(HttpStatus.CREATED, createResponse.getStatusCode());
        assertNotNull(createResponse.getBody());
        assertEquals("john@example.com", createResponse.getBody().getEmail());

        ResponseEntity<Employee> getResponse = restTemplate
                .getForEntity("/api/employees/email/john@example.com?strategy=jpa", Employee.class);

        assertEquals(HttpStatus.OK, getResponse.getStatusCode());
        assertNotNull(getResponse.getBody());
        assertEquals("john@example.com", getResponse.getBody().getEmail());
    }
}
