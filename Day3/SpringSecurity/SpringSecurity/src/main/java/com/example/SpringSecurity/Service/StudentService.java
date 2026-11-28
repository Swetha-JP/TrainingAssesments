package com.example.SpringSecurity.Service;

import com.example.SpringSecurity.Model.Student;
import com.example.SpringSecurity.Repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepo r;

    // Get all students
    public List<Student> getStudents() {
        return r.findAll();
    }

    // Add student
    public void addStudents(Student std) {
        r.save(std);
    }

    // Get student by roll number
    public Student getStudentByRno(int rno) {
        return r.findById(rno).orElse(new Student());
    }

    // Update student
    public void updateStudents(Student std) {
        r.save(std);
    }

    // Delete student by roll number
    public void deleteStudentsByRoll(int rno) {
        r.deleteById(rno);
    }

    // Delete all students
    public void deleteAllStudents() {
        r.deleteAll();
    }

    // Find students by technology
    public List<Student> getStudentsByTech(String tech) {
        return r.findByTech(tech);
    }
}