package com.example.certificate.mapper;

import com.example.certificate.dto.request.StudentRequest;
import com.example.certificate.dto.response.StudentResponse;
import com.example.certificate.entity.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {

    public Student toEntity(StudentRequest request) {
        return new Student(
                request.id(),
                request.name(),
                request.course(),
                request.issuer(),
                request.issueDate()
        );
    }

    public StudentResponse toResponse(Student student) {
        return new StudentResponse(
                student.getId(),
                student.getName(),
                student.getCourse(),
                student.getIssuer(),
                student.getIssueDate()
        );
    }

    public void updateEntity(Student student, StudentRequest request) {
        student.setName(request.name());
        student.setCourse(request.course());
        student.setIssuer(request.issuer());
        student.setIssueDate(request.issueDate());
    }
}
