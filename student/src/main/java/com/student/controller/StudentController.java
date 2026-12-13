package com.student.controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import java.util.Collection;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.student.core.Student;
import com.student.repository.StudentRepository;
import com.student.service.StudentService;

@RestController
@RequestMapping("/student")
@CrossOrigin(origins = "http://localhost:5500")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private StudentRepository studentRepository;

    @GetMapping("/{id}")
    public Student get(@PathVariable long id) {
        return studentService.get(id);
    }

    @GetMapping
    public Collection<Student> getAll() {
        return studentService.getAllStudents();
    }

    @GetMapping("/search/department/{department}")
    public Collection<Student> getByDepartment(@PathVariable String department) {
        return studentService.getStudentsByDepartment(department);
    }

    @PostMapping
    public ResponseEntity<String> add(@RequestBody Student student) {
        studentRepository.save(student);
        return ResponseEntity.accepted().header("location", "/student/" + student.getId()).build();
    }
}