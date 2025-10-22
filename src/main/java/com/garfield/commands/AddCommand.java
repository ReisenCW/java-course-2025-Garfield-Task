package com.garfield.commands;

import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import com.garfield.Tasks.Task;
import com.garfield.Tasks.SimpleTask;
import com.garfield.Tasks.DeadlineTask;
import com.garfield.TaskHandlers.GarfieldTaskRepository;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.UUID;

@Command(
        name = "add",
        description = "Create a new task (simple or with deadline)"
)
public class AddCommand implements Runnable {
    private GarfieldTaskRepository repository;

    public AddCommand(GarfieldTaskRepository repository) {
        this.repository = repository;
    }

    @Option(names = {"-t", "--title"}, required = true, description = "Title of the task")
    private String title;

    @Option(names = {"-d", "--deadline"}, description = "Deadline in ISO-8601 format, e.g. 2025-10-31T23:59")
    private String deadline;

    @Option(names = {"-p", "--priority"}, description = "Priority: LOW, MEDIUM or HIGH")
    private String priority = "MEDIUM";

    @Override
    public void run() {
        String id = UUID.randomUUID().toString();
        Task.TaskPriority pr;
        try {
            pr = Task.TaskPriority.valueOf(priority.toUpperCase());
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid priority, using MEDIUM.");
            pr = Task.TaskPriority.MEDIUM;
        }

        if (deadline != null) {
            try {
                LocalDateTime dt = LocalDateTime.parse(deadline);
                DeadlineTask task = new DeadlineTask(id, title, Task.Status.OPEN, pr, dt);
                repository.save(task);
                System.out.println("Created DeadlineTask with ID: " + id);
            } catch (DateTimeParseException ex) {
                System.err.println("Invalid deadline format. Use ISO-8601 like 2025-10-31T23:59");
            }
        } else {
            SimpleTask task = new SimpleTask(id, title, Task.Status.OPEN, pr);
            repository.save(task);
            System.out.println("Created SimpleTask with ID: " + id);
        }
    }
}