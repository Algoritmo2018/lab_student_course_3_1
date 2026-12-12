package com.student.service;

import java.util.Collection;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.student.core.Student;
import com.student.repository.StudentRepository;
import jakarta.transaction.Transactional;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public Student get(long id) {
        // No Lab antigo era studentRepository.getOne(id)
        // No Spring Boot atual getOne foi removido, usa-se findById
        return studentRepository.findById(id).orElse(null);
    }

    @Override
    public Collection<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    @Transactional
    public void add(Student student) {
        studentRepository.save(student);
    }

    @Override
    public Collection<Student> getStudentsByDepartment(String department) {
        return studentRepository.findByDept(department);
    }
}