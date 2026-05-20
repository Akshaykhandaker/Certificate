package com.example.certificate.dto.response;

public record StudentResponse(
        String id,
        String name,
        String course,
        String issuer,
        String issueDate
) {
}
