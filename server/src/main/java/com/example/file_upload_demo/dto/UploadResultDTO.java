package com.example.file_upload_demo.dto;

import java.util.List;

public record UploadResultDTO(int count, List<PersonDTO> people, String uploader) {
}
