package com.example.habittracker.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class HabitLogDto {
    private LocalDate date;
    private String status;
    private Long habitId;
}