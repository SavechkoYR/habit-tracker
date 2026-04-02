package com.example.habittracker.dto;

import lombok.Data;

@Data
public class HabitDto {
    private String title;
    private String description;
    private String frequency;
    private Long userId;
}