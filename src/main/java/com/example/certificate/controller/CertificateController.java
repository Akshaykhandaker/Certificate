package com.example.certificate.controller;

import com.example.certificate.entity.Student;
import com.example.certificate.service.CertificateService;
import com.example.certificate.service.StudentService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class CertificateController {

    private final StudentService studentService;
    private final CertificateService certificateService;

    public CertificateController(StudentService studentService, CertificateService certificateService) {
        this.studentService = studentService;
        this.certificateService = certificateService;
    }

    @GetMapping("/health")
    public Map<String, Object> health() {
        return Map.of("ok", true, "service", "spring-certificate-api");
    }

    @GetMapping(value = "/api/certificate", produces = MediaType.TEXT_HTML_VALUE)
    public ResponseEntity<String> getCertificate(@RequestParam("student_id") String studentId) {
        Student student = studentService.getStudentEntityById(studentId);
        return ResponseEntity.ok(certificateService.buildCertificateHtml(student));
    }
}
