package com.garfield.commands;

import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import com.garfield.Tasks.Task;
import com.garfield.TaskHandlers.GarfieldTaskRepository;

@Command(
        name = "list",
        description = "List all tasks"
)
public class ListCommand implements Runnable {
    private GarfieldTaskRepository repository;

    public ListCommand(GarfieldTaskRepository repository) {
        this.repository = repository;
    }

    @Option(names = {"-s", "--status"}, description = "Status of the task")
    private String status;

    @Option(names = {"-p", "--priority"}, description = "Priority: LOW, MEDIUM or HIGH")
    private String priority;

    @Override
    public void run() {
        // If status/priority options are not provided, do not filter by them
        Task.Status stFilter = null;
        if (status != null && !status.isBlank()) {
            try {
                stFilter = Task.Status.valueOf(status.trim().toUpperCase());
            } catch (IllegalArgumentException e) {
                System.err.println("Invalid status provided; ignoring status filter.");
            }
        }

        Task.TaskPriority prFilter = null;
        if (priority != null && !priority.isBlank()) {
            try {
                prFilter = Task.TaskPriority.valueOf(priority.trim().toUpperCase());
            } catch (IllegalArgumentException e) {
                System.err.println("Invalid priority provided; ignoring priority filter.");
            }
        }

        System.out.println("Listing tasks" +
                (stFilter != null ? " with Status: " + stFilter : "") +
                (prFilter != null ? " and Priority: " + prFilter : ""));

        for (Task task : repository.findAll()) {
            boolean matches = true;
            if (stFilter != null && task.getStatus() != stFilter) matches = false;
            if (prFilter != null && task.getPriority() != prFilter) matches = false;
            if (matches) {
                System.out.println();
                task.describe();
            }
        }
    }
}