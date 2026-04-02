package com.example.habittracker.controller;

import com.example.habittracker.service.CsvService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequiredArgsConstructor
public class FileUploadController {

    private final CsvService csvService;

    @PostMapping("/upload")
    public String upload(@RequestParam("file") MultipartFile file) {
        csvService.importCsv(file);
        return "redirect:/habits-page";
    }
}
