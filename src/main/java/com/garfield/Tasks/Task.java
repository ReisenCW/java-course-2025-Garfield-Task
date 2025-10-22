package com.garfield.Tasks;

import java.time.LocalDateTime;

public abstract class Task {
    public enum Status {
        OPEN,
        DONE
    }
    public enum TaskPriority {
        LOW,
        MEDIUM,
        HIGH
    }

    protected String id;
    protected String title;
    protected LocalDateTime createdAt;
    protected Status status;
    protected TaskPriority priority;
    public Task(String id, String title, Status status, TaskPriority priority) {
        this.id = id;
        this.title = title;
        this.status = status;
        this.priority = priority;
        createdAt = java.time.LocalDateTime.now();
    }

    public abstract void describe();
    public String getId() {
        return id;
    }
    public Status getStatus() {
        return status;
    }
    public String getTitle() {
        return title;
    }
    public TaskPriority getPriority() {
        return priority;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
