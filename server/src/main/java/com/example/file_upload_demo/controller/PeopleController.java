package com.example.file_upload_demo.controller;

import com.example.file_upload_demo.dto.UploadResultDTO;
import com.example.file_upload_demo.service.CsvService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/people")
public class PeopleController {

    private final CsvService csvService;

    @Autowired
    public PeopleController(CsvService csvService) {
        this.csvService = csvService;
    }

    @PostMapping(
            path = "/uploadcsv",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<UploadResultDTO> uploadCsv(@RequestPart("csv") MultipartFile file, String uploader) {
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        String originalName = file.getOriginalFilename() != null ? file.getOriginalFilename() : "";
        if (!originalName.toLowerCase().endsWith(".csv")) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(csvService.processCsv(file, uploader));
    }
}
