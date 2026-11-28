package com.example.SpringSecurity.Repo;

import com.example.SpringSecurity.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepo extends JpaRepository<Student, Integer> {

    List<Student> findByTech(String tech);

}