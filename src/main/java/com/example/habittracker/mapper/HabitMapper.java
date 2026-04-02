package com.example.habittracker.mapper;

import com.example.habittracker.dto.HabitDto;
import com.example.habittracker.entity.Habit;
import com.example.habittracker.enums.Frequency;

public class HabitMapper {

    public static Habit toEntity(HabitDto dto) {
        return Habit.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .frequency(Frequency.valueOf(dto.getFrequency()))
                .build();
    }
}