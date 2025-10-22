package com.garfield.Tasks;

public class SimpleTask extends Task{
    public SimpleTask(String id, String title, Task.Status status, Task.TaskPriority priority) {
        super(id, title, status, priority);
    }

    @Override
    public void describe() {
        System.out.printf("\nSimple Task [ID: %s]\nTitle: %s\nCreated At: %s\nStatus: %s\nPriority: %s\n", id, title, createdAt, status, priority);
    }
}
