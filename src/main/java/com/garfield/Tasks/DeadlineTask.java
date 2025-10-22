package com.garfield.Tasks;

import java.time.LocalDateTime;

public class DeadlineTask extends Task{
    private LocalDateTime deadLine;
    public DeadlineTask(String id, String title, Task.Status status, Task.TaskPriority priority, LocalDateTime deadLine) {
        super(id, title, status, priority);
        this.deadLine = deadLine;
    }

    @Override
    public void describe() {
        String timeHint;
        if(deadLine.isBefore(LocalDateTime.now())) {
            timeHint = "Overdue";
        } else {
            // 显示剩余时间
            java.time.Duration duration = java.time.Duration.between(LocalDateTime.now(), deadLine);
            long days = duration.toDays();
            long hours = duration.toHours() % 24;
            long minutes = duration.toMinutes() % 60;
            timeHint = String.format("Time left: %d days, %d hours, %d minutes", days, hours, minutes);
        }
        System.out.printf("\nDeadline Task [ID: %s]\nTitle: %s\nCreated At: %s\nStatus: %s\nPriority: %s\nDeadline: %s\n%s\n", id, title, createdAt, status, priority, deadLine, timeHint);
    }
}
