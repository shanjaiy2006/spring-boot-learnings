package com.example.spring_boot_learning.service;

import com.example.spring_boot_learning.repository.StudentRepository;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import com.example.spring_boot_learning.models.StudentEntity;

@Component
public class StudentService {

    private final StudentRepository studentRepository;
    private static final Logger log = LoggerFactory.getLogger(StudentService.class);

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public StudentEntity createStudent(StudentEntity studentEntity) {
        log.info("Created student with id: {}", studentEntity.getId());
        return studentRepository.save(studentEntity);
    }

    public StudentEntity getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("student record with no student id {}", id);
                    return new RuntimeException("student is empty");
                });
    }

    public List<StudentEntity> getAllStudents() {
        return studentRepository.findAll();
    }

    public StudentEntity updateStudent(StudentEntity studentEntity) {
        return studentRepository.save(studentEntity);
    }

    public StudentEntity updateStudentById(Long id, StudentEntity updatedStudentEntity) {
        Optional<StudentEntity> studentEntity = studentRepository.findById(id);

        StudentEntity existingStudent = studentEntity.orElseThrow(() -> new RuntimeException("student not found"));
        existingStudent.setName(updatedStudentEntity.getName());
        existingStudent.setRollNo(updatedStudentEntity.getRollNo());
        existingStudent.setGender(updatedStudentEntity.getGender());
        existingStudent.setPassed(updatedStudentEntity.isPassed());
        return studentRepository.save(existingStudent);

    }

    public Page<StudentEntity> getAllStudentsByPage(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        return studentRepository.findAll(pageable);
    }

    public void deleteStudentById(Long id) {
        StudentEntity studentEntity = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("student not found"));
        studentRepository.delete(studentEntity);
    }

}
