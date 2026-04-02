package com.example.habittracker.controller;

import com.example.habittracker.dto.HabitLogDto;
import com.example.habittracker.entity.HabitLog;
import com.example.habittracker.service.HabitLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/logs")
@RequiredArgsConstructor
public class HabitLogController {

    private final HabitLogService habitLogService;

    @PostMapping
    public HabitLog create(@RequestBody HabitLogDto dto) {
        return habitLogService.create(dto);
    }

    @GetMapping
    public List<HabitLog> getAll() {
        return habitLogService.getAll();
    }
}
