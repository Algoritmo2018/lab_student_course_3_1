package com.student.service;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import com.student.core.Student;

@SpringBootTest
public class StudentServiceTest {
    @Autowired
    private StudentService studentService;

    @Test
    void testGet() {
        Student s = studentService.get(1);
        assertNotNull(s);
        assertEquals("Eric", s.getFirstName());
    }

    @Test
    void testGetAll() {
        assertEquals(5, studentService.getAllStudents().size());
    }

    @Test
    void testGetByDept() {
        assertEquals(2, studentService.getStudentsByDepartment("Physics").size());
    }
}
