package com.garfield.commands;

import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import com.garfield.Tasks.TaskException;
import com.garfield.TaskHandlers.GarfieldTaskRepository;

@Command(
        name = "remove",
        description = "Remove a task"
)
public class RemoveCommand implements Runnable {
    private GarfieldTaskRepository repository;

    public RemoveCommand(GarfieldTaskRepository repository) {
        this.repository = repository;
    }

    @Option(names = {"-i", "--id"}, required = true, description = "ID of the task to remove")
    private String taskId;

    @Override
    public void run() {
        try{
            repository.deleteById(taskId);
            System.out.println("Task with ID " + taskId + " has been removed.");
        }
        catch(TaskException e) {
            System.err.println(e.getMessage());
        }
    }
}