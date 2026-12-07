package driver;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TaskFileManager {
    private final Path filePath;

    public TaskFileManager(String fileName) {
        filePath = Path.of(fileName);
    }

    public ArrayList<Task> loadTasks() {
        ArrayList<Task> tasks = new ArrayList<>();
        if (!Files.exists(filePath)) {
            return tasks;
        }

        try {
            List<String> lines = Files.readAllLines(filePath);

            for (int i = 0; i < lines.size(); i++) {
                if (lines.get(i).isBlank()) {
                    continue;
                }

                try {
                    tasks.add(Task.fromFileString(lines.get(i)));
                } catch (RuntimeException exception) {
                    System.out.println("Skipping invalid record on line " + (i + 1) + ".");
                }
            }
        } catch (IOException exception) {
            System.out.println("Could not load tasks: " + exception.getMessage());
        }

        return tasks;
    }

    public void saveTasks(ArrayList<Task> tasks) {
        ArrayList<String> lines = new ArrayList<>();
        for (Task task : tasks) {
            lines.add(task.toFileString());
        }

        try {
            Files.write(filePath, lines);
        } catch (IOException exception) {
            System.out.println("Unable to save tasks: " + exception.getMessage());
        }
    }
}
