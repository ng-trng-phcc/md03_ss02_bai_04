package com.example.taskmanagement.models.repositories;

import com.example.taskmanagement.models.entities.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TaskRepository {
    List<Task> tasks = new ArrayList<>();

    public TaskRepository() {
        tasks.addAll(List.of(
                new Task(1, "Fix login bug", "Users cannot log in with valid credentials", "HIGH", 1),
                new Task(2, "Add dark mode", "Implement dark mode toggle in settings", "MEDIUM", 2),
                new Task(3, "Update user profile page", "Redesign the profile page layout", "LOW", 3),
                new Task(4, "Optimize database queries", "Improve performance of slow queries", "HIGH", 1),
                new Task(5, "Write unit tests", "Cover core services with unit tests", "MEDIUM", 2),
                new Task(6, "Add search feature", "Implement full-text search for tasks", "MEDIUM", 3),
                new Task(7, "Fix notification bug", "Push notifications not being delivered", "HIGH", 1),
                new Task(8, "Create API documentation", "Document all REST endpoints with Swagger", "LOW", 2),
                new Task(9, "Implement pagination", "Add pagination to task list endpoint", "MEDIUM", 3),
                new Task(10, "Refactor authentication", "Migrate from JWT to OAuth2", "LOW", 1)
        ));
    }

    public List<Task> findAll() {
        return tasks;
    }

    public Task save(Task task) {
        int nextId = tasks.stream().mapToInt(Task::getId).max().orElse(0) + 1;

        task.setId(nextId);
        tasks.add(task);
        return task;
    }
}
