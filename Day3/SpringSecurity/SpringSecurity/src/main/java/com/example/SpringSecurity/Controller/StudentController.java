package com.example.SpringSecurity.Controller;
import com.example.SpringSecurity.Model.Student;
import com.example.SpringSecurity.Service.StudentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    StudentService s;

    // Get all students
    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return s.getStudents();
    }

    // Add student
    @PostMapping("/students")
    public String addStudent(@RequestBody Student std) {
        s.addStudents(std);
        return "success";
    }

    // Get student by roll number
    @GetMapping("/student/{rno}")
    public Student getStudent(@PathVariable("rno") int rno) {
        return s.getStudentByRno(rno);
    }

    // Update student
    @PutMapping("/students")
    public String updateStudent(@RequestBody Student std) {
        s.updateStudents(std);
        return "updated";
    }

    // Delete student by roll number
    @DeleteMapping("/students/{rno}")
    public String deleteStudentByRoll(@PathVariable("rno") int rno) {
        s.deleteStudentsByRoll(rno);
        return "deleted";
    }

    // Delete all students
    @DeleteMapping("/students/clear")
    public String deleteAllStudents() {
        s.deleteAllStudents();
        return "Fully deleted";
    }

    // Search by technology
    @GetMapping("/students/technology/{tech}")
    public List<Student> getStudentsByTechnology(
            @PathVariable("tech") String tech) {
        return s.getStudentsByTech(tech);
    }
}