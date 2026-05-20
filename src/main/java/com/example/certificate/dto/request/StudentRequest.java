package com.example.certificate.dto.request;

import jakarta.validation.constraints.NotBlank;

public record StudentRequest(
        @NotBlank(message = "id is required") String id,
        @NotBlank(message = "name is required") String name,
        @NotBlank(message = "course is required") String course,
        @NotBlank(message = "issuer is required") String issuer,
        @NotBlank(message = "issueDate is required") String issueDate
) {
}
