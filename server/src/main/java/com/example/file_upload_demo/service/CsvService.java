package com.example.file_upload_demo.service;

import com.example.file_upload_demo.dto.PersonDTO;
import com.example.file_upload_demo.dto.UploadResultDTO;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class CsvService {


    public UploadResultDTO processCsv(MultipartFile csv, String uploader) {
        List<PersonDTO> results = new ArrayList<>();
        try {
            Reader reader = new BufferedReader(new InputStreamReader(csv.getInputStream(), StandardCharsets.UTF_8));
            CSVFormat format = CSVFormat.DEFAULT.builder()
                    .setHeader() // read the first record as header
                    .setSkipHeaderRecord(true)
                    .setTrim(true)
                    .setIgnoreEmptyLines(true)
                    .build();
            CSVParser parser = new CSVParser(reader, format);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            parser.stream().forEach(record -> {
                String name = record.get("name"); // will need validation
                String email = record.get("email"); // will need validation
                LocalDate dateOfBirth = LocalDate.parse(record.get("dateOfBirth"), formatter); // will need validation / Exception handling
                PersonDTO personDTO = new PersonDTO(name, email, dateOfBirth);
                results.add(personDTO);
            });
        } catch (IOException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        return new UploadResultDTO(results.size(), results, uploader);
    }
}
