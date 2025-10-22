package com.garfield.TaskHandlers;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.garfield.Tasks.Task;
import com.garfield.Tasks.TaskException;

import java.util.HashMap;

public class InMemoryGarfieldTaskRepository implements GarfieldTaskRepository {
    private Map<String, Task> taskMap = new HashMap<>(); // id : task
    @Override
    public void save(Task task) {
        taskMap.put(task.getId(), task);
    }

    @Override
    public Task findById(String id) throws TaskException {
        Task task = taskMap.get(id);
        if (task == null) {
            throw new TaskException("Task with ID " + id + " not found.");
        }
        return task;
    }

    @Override
    public List<Task> findAll() {
        return new ArrayList<>(taskMap.values());
    }

    @Override
    public void deleteById(String id) throws TaskException {
        if (taskMap.remove(id) == null) {
            throw new TaskException("Task with ID " + id + " not found.");
        }
    }

    @Override
    public List<Task> findByStatus(Task.Status status) {
        List<Task> result = new ArrayList<>();
        for (Task task : taskMap.values()) {
            if (task.getStatus() == status) {
                result.add(task);
            }
        }
        return result;
    }

    @Override
    public void update(Task task) throws TaskException {
        if (!taskMap.containsKey(task.getId())) {
            throw new TaskException("Task with ID " + task.getId() + " not found.");
        }
        taskMap.put(task.getId(), task);
    }
}
