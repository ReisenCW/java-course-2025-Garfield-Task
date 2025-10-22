package com.garfield.commands;

import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import com.garfield.Tasks.Task;
import com.garfield.Tasks.TaskException;
import com.garfield.TaskHandlers.GarfieldTaskRepository;

@Command(
        name = "done",
        description = "Mark a task as done"
)
public class DoneCommand implements Runnable {
    private GarfieldTaskRepository repository;

    public DoneCommand(GarfieldTaskRepository repository) {
        this.repository = repository;
    }

    @Option(names = {"-i", "--id"}, required = true, description = "ID of the task to mark as done")
    private String taskId;

    @Override
    public void run() {
        try{
            Task task = repository.findById(taskId);
            if (task == null) {
                System.err.println("Task with ID " + taskId + " not found.");
                return;
            }

            task.setStatus(Task.Status.DONE);
            repository.save(task);
            System.out.println("Task with ID " + taskId + " marked as DONE.");
        }
        catch(TaskException e) {
            System.err.println(e.getMessage());
        }
    }
}