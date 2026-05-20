package com.example.certificate.exception;

public class StudentAlreadyExistsException extends RuntimeException {
    public StudentAlreadyExistsException(String studentId) {
        super("Student already exists with id: " + studentId);
    }
}
