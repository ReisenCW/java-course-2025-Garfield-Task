package com.garfield.commands;

import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import com.garfield.TaskHandlers.PomodoroTimer;

@Command(
        name = "timer",
        description = "Create a new timer for work and break intervals"
)
public class TimerCommand implements Runnable {
    PomodoroTimer timer;

    public TimerCommand(PomodoroTimer timer) {
        this.timer = timer;
    }

    @Option(names = {"-w", "--work"}, required = true, description = "Work duration in seconds")
    private int work;

    @Option(names = {"-b", "--break"}, required = true, description = "Break duration in seconds")
    private int breakTime;

    @Option(names = {"-c", "--cycles"}, required = true, description = "Number of cycles")
    private int cycles;

    @Option(names = {"-d", "--countdown"}, description = "whether to enable countdown")
    private String countdown;

    @Override
    public void run() {
        boolean countdown = false;
        if (this.countdown != null) {
            countdown = Boolean.parseBoolean(this.countdown);
        }
        timer.startTimer(work, breakTime, cycles, countdown);
    }
}