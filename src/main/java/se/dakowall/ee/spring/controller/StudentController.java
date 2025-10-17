package se.dakowall.ee.spring.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import se.dakowall.ee.spring.service.StudentService;

@RestController
public class StudentController {
    private final StudentService studentService ; // interface
    public StudentController (StudentService studentService ) {
        this.studentService = studentService ;
    }
    @GetMapping("/student")
    public String getStudent() {
        return studentService .getStudentInfo (1L);
    }
}
