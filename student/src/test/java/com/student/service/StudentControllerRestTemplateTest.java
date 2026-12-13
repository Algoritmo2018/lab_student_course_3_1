package com.student.service;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import com.student.core.Student;

public class StudentControllerRestTemplateTest {

    private RestTemplate restTemplate = new RestTemplate();

    @Test
    public void testPostWithFeesOver200ShouldRollback() {
        Student student = new Student();
        student.setFirstName("Rollback");
        student.setSurname("Test");
        student.setDept("Physics");
        student.setFees(300.00);

        try {
            restTemplate.postForEntity("http://localhost:8080/student", student, String.class);
            fail("Devia ter lançado BAD_REQUEST");
        } catch (HttpClientErrorException e) {
            assertEquals(HttpStatus.BAD_REQUEST, e.getStatusCode());
        }
    }
}