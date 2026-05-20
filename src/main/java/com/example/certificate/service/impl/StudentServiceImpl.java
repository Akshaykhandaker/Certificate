package com.example.certificate.service.impl;

import com.example.certificate.dto.request.StudentRequest;
import com.example.certificate.dto.response.StudentResponse;
import com.example.certificate.entity.Student;
import com.example.certificate.exception.StudentAlreadyExistsException;
import com.example.certificate.exception.StudentNotFoundException;
import com.example.certificate.mapper.StudentMapper;
import com.example.certificate.repository.StudentRepository;
import com.example.certificate.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public StudentServiceImpl(StudentRepository studentRepository, StudentMapper studentMapper) {
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
    }

    @Override
    public List<StudentResponse> getAllStudents() {
        return studentRepository.findAll().stream().map(studentMapper::toResponse).toList();
    }

    @Override
    public StudentResponse getStudentById(String id) {
        return studentMapper.toResponse(getStudentEntityById(id));
    }

    @Override
    public Student getStudentEntityById(String id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    @Override
    public StudentResponse createStudent(StudentRequest request) {
        if (studentRepository.existsById(request.id())) {
            throw new StudentAlreadyExistsException(request.id());
        }
        Student created = studentRepository.save(studentMapper.toEntity(request));
        return studentMapper.toResponse(created);
    }

    @Override
    public StudentResponse updateStudent(String id, StudentRequest request) {
        Student existing = getStudentEntityById(id);
        studentMapper.updateEntity(existing, request);
        Student updated = studentRepository.save(existing);
        return studentMapper.toResponse(updated);
    }

    @Override
    public void deleteStudent(String id) {
        Student existing = getStudentEntityById(id);
        studentRepository.delete(existing);
    }
}
