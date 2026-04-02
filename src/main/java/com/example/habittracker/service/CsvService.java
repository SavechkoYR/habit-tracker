package com.example.habittracker.service;

import com.example.habittracker.dto.HabitDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;

@Service
@RequiredArgsConstructor
public class CsvService {

    private final HabitService habitService;

    public void importCsv(MultipartFile file) {

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(file.getInputStream()))) {

            String line;
            boolean isFirst = true;

            while ((line = reader.readLine()) != null) {

                if (isFirst) {
                    isFirst = false;
                    continue;
                }

                String[] data = line.split(",");

                HabitDto dto = new HabitDto();
                dto.setTitle(data[0]);
                dto.setDescription(data[1]);
                dto.setFrequency(data[2]);
                dto.setUserId(Long.parseLong(data[3]));

                habitService.create(dto);
            }

        } catch (Exception e) {
            throw new RuntimeException("Error parsing CSV");
        }
    }
}
