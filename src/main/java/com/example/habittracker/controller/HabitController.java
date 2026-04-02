package com.example.habittracker.controller;


import com.example.habittracker.dto.HabitDto;
import com.example.habittracker.entity.Habit;
import com.example.habittracker.service.HabitService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/habits")
@RequiredArgsConstructor
public class HabitController {

    private final HabitService habitService;

    @PostMapping
    public Habit create(@RequestBody HabitDto dto) {
        return habitService.create(dto);
    }

    @GetMapping
    public List<Habit> getAll() {
        return habitService.getAll();
    }
}