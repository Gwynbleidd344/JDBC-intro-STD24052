package poo.review.jdbcintro.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import poo.review.jdbcintro.model.Task;
import poo.review.jdbcintro.repository.TaskRepository;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskRepository taskRepository;

    public TaskController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @PostMapping("/init")
    public String initDatabase() {
        taskRepository.createTable();
        taskRepository.save(new Task("Learn Spring Web", true));
        taskRepository.save(new Task("Create a REST controller", true));
        taskRepository.save(new Task("Test endpoints", false));
        return "Database initialized with sample tasks.";
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Task createTask(@RequestBody Task task) {
        return taskRepository.save(task);
    }

    @GetMapping
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }
}
