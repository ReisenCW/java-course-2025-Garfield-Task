package com.garfield.commands;

import picocli.CommandLine.Command;

@Command(
    name = "version",
    description = "Show application version"
)
public class VersionCommand implements Runnable {
    @Override
    public void run() {
        System.out.println("GarfieldTask 1.0");
    }
}
