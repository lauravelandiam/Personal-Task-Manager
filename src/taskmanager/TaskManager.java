package taskmanager;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// This class manages the list of tasks and the file.
public class TaskManager {

    // final: the file name never changes
    private static final String FILE_NAME = "tasks.txt";

    // The list uses the List interface, the real object is an ArrayList.
    // It can hold SimpleTask and DeadlineTask objects (polymorphism).
    private List<Task> tasks = new ArrayList<>();

    // Method overloading: two versions of addTask
    public void addTask(String title) {
        tasks.add(new SimpleTask(clean(title)));
    }

    public void addTask(String title, String dueDate) {
        tasks.add(new DeadlineTask(clean(title), clean(dueDate)));
    }

    public void removeTask(int id) throws TaskNotFoundException {
        Task task = findById(id);
        tasks.remove(task);
    }

    public void completeTask(int id) throws TaskNotFoundException {
        Task task = findById(id);
        task.markAsCompleted();
    }

    public void showPendingTasks() {
        System.out.println("--- Pending tasks ---");
        int count = 0;
        for (Task task : tasks) {
            if (!task.isCompleted()) {
                System.out.println(task); // calls the right toString() of each subclass
                count++;
            }
        }
        if (count == 0) {
            System.out.println("No pending tasks. Well done!");
        }
    }

    public void showAllTasks() {
        System.out.println("--- All tasks ---");
        if (tasks.isEmpty()) {
            System.out.println("The list is empty.");
        }
        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    // synchronized: only one thread at a time can save the file
    public synchronized void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Task task : tasks) {
                writer.write(task.toFileLine());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }

    public void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return; // first time running the program, nothing to load
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length < 5) {
                    continue; // ignore badly formed lines
                }

                String type = parts[0];
                int id = Integer.parseInt(parts[1]);
                String title = parts[2];
                boolean completed = Boolean.parseBoolean(parts[3]);
                String extra = parts[4];

                if (type.equals("DEADLINE")) {
                    tasks.add(new DeadlineTask(id, title, completed, extra));
                } else {
                    tasks.add(new SimpleTask(id, title, completed));
                }
            }
            System.out.println("Loaded " + tasks.size() + " task(s) from " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("The file contains invalid data: " + e.getMessage());
        }
    }

    // Private helper: looks for a task or throws our own exception
    private Task findById(int id) throws TaskNotFoundException {
        for (Task task : tasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        throw new TaskNotFoundException(id);
    }

    // The file uses ";" as a separator, so we remove it from the user's text
    private String clean(String text) {
        return text.replace(";", ",");
    }
}
