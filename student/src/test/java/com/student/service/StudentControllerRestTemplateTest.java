package com.student.service;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import com.student.core.Student;

public class StudentControllerRestTemplateTest {

    @Test
    public void testPostAndGet() {
        RestTemplate restTemplate = new RestTemplate();

        Student student = new Student("Test", "User", "Physics", 1500);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Student> request = new HttpEntity<>(student, headers);

        // 1. POST - cria o aluno novo
        ResponseEntity<String> response = restTemplate.postForEntity(
            "http://localhost:8080/student", request, String.class);

        String location = response.getHeaders().getFirst("location");
        System.out.println("Location: " + location);

        // 2. GET - vai buscar o aluno novo pelo location header
        Student retrieved = restTemplate.getForObject(
            "http://localhost:8080" + location, Student.class);

        System.out.println("Retrieved: " + retrieved.getFirstName() + " " + retrieved.getSurname()
            + " id=" + retrieved.getId() + " dept=" + retrieved.getDept());
    }
}