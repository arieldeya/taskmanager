package com.ariel.taskmanager.controller;

import com.ariel.taskmanager.model.Task;
import com.ariel.taskmanager.repository.TaskRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class TaskController {

    private final TaskRepository taskRepository;

    public TaskController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @GetMapping("/")
    public String home(Model model) {
        List<Task> tasks = taskRepository.findAll(); // get all tasks
        model.addAttribute("tasks", tasks);
        return "index"; // Thymeleaf template name
    }
}