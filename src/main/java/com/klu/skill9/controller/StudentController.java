package com.klu.skill9.controller;

import org.springframework.web.bind.annotation.*;

import com.klu.skill9.exception.*;
import com.klu.skill9.model.Student;

@RestController
public class StudentController {

    @GetMapping("/student/{id}")
    public Student getStudent(@PathVariable String id) {

        int studentId;

        try {
            studentId = Integer.parseInt(id);
        } catch(Exception e) {
            throw new InvalidInputException("Student ID must be numeric");
        }

        if(studentId != 1) {
            throw new StudentNotFoundException("Student with ID " + id + " not found");
        }

        return new Student(1,"Rahul","Computer Science");
    }
}