package com.example.habittracker.service;

import com.example.habittracker.dto.HabitLogDto;
import com.example.habittracker.entity.Habit;
import com.example.habittracker.entity.HabitLog;
import com.example.habittracker.mapper.HabitLogMapper;
import com.example.habittracker.repository.HabitLogRepository;
import com.example.habittracker.repository.HabitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HabitLogService {

    private final HabitLogRepository habitLogRepository;
    private final HabitRepository habitRepository;

    public HabitLog create(HabitLogDto dto) {
        HabitLog log = HabitLogMapper.toEntity(dto);
        Habit habit = habitRepository.findById(dto.getHabitId()).orElseThrow();
        log.setHabit(habit);
        return habitLogRepository.save(log);
    }

    public List<HabitLog> getAll() {
        return habitLogRepository.findAll();
    }
}