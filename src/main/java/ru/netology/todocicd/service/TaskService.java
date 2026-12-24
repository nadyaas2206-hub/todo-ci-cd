package ru.netology.todocicd.service;

import org.springframework.stereotype.Service;
import ru.netology.todocicd.model.Task;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TaskService {
    private final List<Task> tasks = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public List<Task> getAll() {
        return new ArrayList<>(tasks);
    }

    public Task create(Task task) {
        task.setId(idCounter.getAndIncrement());
        task.setCreatedAt(LocalDate.now());
        tasks.add(task);
        return task;
    }

    public Optional<Task> getById(Long id) {
        return tasks.stream().filter(t -> t.getId().equals(id)).findFirst();
    }

    public Task update(Long id, Task updated) {
        Task existing = getById(id).orElseThrow();
        existing.setTitle(updated.getTitle());
        existing.setCompleted(updated.isCompleted());
        return existing;
    }

    public boolean delete(Long id) {
        return tasks.removeIf(t -> t.getId().equals(id));
    }
}
