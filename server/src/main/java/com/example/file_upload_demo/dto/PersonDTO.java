package com.example.file_upload_demo.dto;

import java.time.LocalDate;

public record PersonDTO(String name, String email, LocalDate dateOfBirth) {
}
