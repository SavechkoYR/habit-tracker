package com.example.habittracker.mapper;

import com.example.habittracker.dto.HabitLogDto;
import com.example.habittracker.entity.HabitLog;
import com.example.habittracker.enums.HabitStatus;

public class HabitLogMapper {

    public static HabitLog toEntity(HabitLogDto dto) {
        return HabitLog.builder()
                .date(dto.getDate())
                .status(HabitStatus.valueOf(dto.getStatus()))
                .build();
    }
}
