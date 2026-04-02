package com.example.habittracker;

import com.example.habittracker.service.HabitService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class ViewController {

    private final HabitService habitService;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/habits-page")
    public String habitsPage(Model model) {
        model.addAttribute("habits", habitService.getAll());
        return "habits";
    }

    @PostMapping("/habits-page")
    public String addHabit(@RequestParam String title,
                           @RequestParam String description,
                           @RequestParam String frequency,
                           @RequestParam Long userId) {

        habitService.createFromForm(title, description, frequency, userId);
        return "redirect:/habits-page";
    }

    @GetMapping("/upload-page")
    public String uploadPage() {
        return "upload";
    }
}
