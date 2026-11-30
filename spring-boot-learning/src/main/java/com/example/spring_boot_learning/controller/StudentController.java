package com.example.spring_boot_learning.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.spring_boot_learning.models.StudentEntity;
import com.example.spring_boot_learning.service.StudentService;

import io.micrometer.core.ipc.http.HttpSender.Response;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@RequestMapping("/student")
@RestController
@Slf4j
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/post")
    public ResponseEntity<StudentEntity> createStudent(@Valid @RequestBody StudentEntity studentEntity) {
        return new ResponseEntity<>(studentService.createStudent(studentEntity), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentEntity> getStudentById(@PathVariable Long id) {
        try {
            StudentEntity studentEntity = studentService.getStudentById(id);
            return new ResponseEntity<>(studentEntity, HttpStatus.OK);
        } catch (RuntimeException e) {
            log.info("This is a catch block of getStudentById method");
            log.warn("This is a warning log of getStudentById method");
            log.error("This is a error log of getStudentById method", e);
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/searchByName")
    public String searchStudent(@RequestParam(name = "name") String name) {
        return "Searching student: " + name;
    }

    @GetMapping
    public ResponseEntity<List<StudentEntity>> getAllStudents() {
        return new ResponseEntity<List<StudentEntity>>(studentService.getAllStudents(), HttpStatus.OK);
    }

    @GetMapping("/page")
    public ResponseEntity<Page<StudentEntity>> getStudentsByPage(@RequestParam int page, @RequestParam int size) {
        return new ResponseEntity<>(studentService.getAllStudentsByPage(page, size), HttpStatus.OK);
    }

    @PutMapping("/update")
    public StudentEntity updateStudent(@Valid @RequestBody StudentEntity studentEntity) {
        return studentService.updateStudent(studentEntity);
    }

    @PutMapping("/update/{id}")
    public StudentEntity updateStudentById(@PathVariable Long id, @RequestBody StudentEntity studentEntity) {
        return studentService.updateStudentById(id, studentEntity);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudentById(@PathVariable Long id) {
        studentService.deleteStudentById(id);
        return ResponseEntity.ok("student deleted successfully");
    }

}
