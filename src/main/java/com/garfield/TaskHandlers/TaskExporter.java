package com.garfield.TaskHandlers;

import java.util.List;

import com.garfield.Tasks.Task;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.FileWriter;
import java.io.IOException;

public class TaskExporter {
    public void exportTasks(List<Task> tasks, String filename){
        Gson gson = new GsonBuilder()
            // nice formatting
            .setPrettyPrinting()
            // write a typeAdapter for type LocalDateTime
            .registerTypeAdapter(LocalDateTime.class, new JsonSerializer<LocalDateTime>() {
                private final DateTimeFormatter fmt = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

                @Override
                public JsonPrimitive serialize(LocalDateTime src, java.lang.reflect.Type typeOfSrc, JsonSerializationContext context) {
                    return new JsonPrimitive(src.format(fmt));
                }
            })
            .create();

        String json = gson.toJson(tasks);
        // write json string into "filename", and handle IOException
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write(json);
            writer.flush();
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }
}
