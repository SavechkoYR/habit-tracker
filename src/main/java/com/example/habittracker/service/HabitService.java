package com.example.habittracker.service;

import com.example.habittracker.dto.HabitDto;
import com.example.habittracker.entity.Habit;
import com.example.habittracker.entity.User;
import com.example.habittracker.mapper.HabitMapper;
import com.example.habittracker.repository.HabitRepository;
import com.example.habittracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HabitService {

    private final HabitRepository habitRepository;
    private final UserRepository userRepository;

    public Habit create(HabitDto dto) {
        Habit habit = HabitMapper.toEntity(dto);
        User user = userRepository.findById(dto.getUserId()).orElseThrow();
        habit.setUser(user);
        return habitRepository.save(habit);
    }

    public List<Habit> getAll() {
        return habitRepository.findAll();
    }

    public void createFromForm(String title, String description, String frequency, Long userId) {
        HabitDto dto = new HabitDto();
        dto.setTitle(title);
        dto.setDescription(description);
        dto.setFrequency(frequency);
        dto.setUserId(userId);
        create(dto);
    }
}
