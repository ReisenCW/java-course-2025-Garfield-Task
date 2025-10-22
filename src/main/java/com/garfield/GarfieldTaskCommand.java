package com.garfield;

import com.garfield.TaskHandlers.GarfieldTaskRepository;
import com.garfield.TaskHandlers.InMemoryGarfieldTaskRepository;
import com.garfield.TaskHandlers.PomodoroTimer;
import com.garfield.TaskHandlers.TaskExporter;

import picocli.CommandLine.Command;

// This is the main command. Students will add subcommands to it.
@Command(
    name = "GarfieldTask",
    version = "GarfieldTask 1.0",
    mixinStandardHelpOptions = true, // Adds --help and --version options
    description = "A command-line tool to help Garfield manage his tasks."
)
public class GarfieldTaskCommand {
    public GarfieldTaskRepository repository = new InMemoryGarfieldTaskRepository();
    public PomodoroTimer timer = new PomodoroTimer();
    public TaskExporter exporter = new TaskExporter();
}
