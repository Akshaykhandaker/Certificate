package com.example.certificate.service;

import com.example.certificate.dto.request.StudentRequest;
import com.example.certificate.dto.response.StudentResponse;
import com.example.certificate.entity.Student;

import java.util.List;

public interface StudentService {
    List<StudentResponse> getAllStudents();
    StudentResponse getStudentById(String id);
    Student getStudentEntityById(String id);
    StudentResponse createStudent(StudentRequest request);
    StudentResponse updateStudent(String id, StudentRequest request);
    void deleteStudent(String id);
}
