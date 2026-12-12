package com.cloudlab.cloud_lab_springapp.controller;



import com.cloudlab.cloud_lab_springapp.dto.StudentRequest;
import com.cloudlab.cloud_lab_springapp.entity.Student;
import com.cloudlab.cloud_lab_springapp.repository.StudentRepository;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentRepository repository;

    public StudentController(StudentRepository repository) {
        this.repository = repository;
    }

    // GET all students
    @GetMapping
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // GET student by ID
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {

        return repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Student not found"
            ));
    }

    // CREATE student
    @PostMapping
    public ResponseEntity<Student> createStudent(
            @Valid @RequestBody StudentRequest request) {

        if (repository.existsByEmail(request.email())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Email already exists"
            );
        }

        Student student = new Student(
            request.fullName(),
            request.email(),
            request.course(),
            request.yearOfStudy()
        );

        Student savedStudent = repository.save(student);

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(savedStudent);
    }

    // UPDATE student
    @PutMapping("/{id}")
    public Student updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentRequest request) {

        Student student = repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Student not found"
            ));

        if (repository.existsByEmailAndIdNot(
                request.email(), id)) {

            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Email already exists"
            );
        }

        student.setFullName(request.fullName());
        student.setEmail(request.email());
        student.setCourse(request.course());
        student.setYearOfStudy(request.yearOfStudy());

        return repository.save(student);
    }

    // DELETE student
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(
            @PathVariable Long id) {

        Student student = repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Student not found"
            ));

        repository.delete(student);

        return ResponseEntity.noContent().build();
    }
}

