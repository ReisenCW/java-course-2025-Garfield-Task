package com.garfield.commands;

import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import com.garfield.TaskHandlers.GarfieldTaskRepository;
import com.garfield.TaskHandlers.TaskExporter;

@Command(
        name = "export",
        description = "Export tasks to a file"
)
public class ExportCommand implements Runnable {
    private TaskExporter exporter;
    private GarfieldTaskRepository repository;

    public ExportCommand(TaskExporter exporter, GarfieldTaskRepository repository) {
        this.exporter = exporter;
        this.repository = repository;
    }

    @Option(names = {"-f", "--file"}, description = "File to export tasks to")
    private String filePath;

    @Override
    public void run() {
        exporter.exportTasks(repository.findAll(), filePath);
    }
}