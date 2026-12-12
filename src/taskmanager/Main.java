package taskmanager;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        manager.loadFromFile();

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== Personal Task Manager ===");

        while (running) {
            printMenu();
            String option = scanner.nextLine().trim();

            try {
                switch (option) {
                    case "1":
                        addTask(manager, scanner);
                        break;
                    case "2":
                        manager.showAllTasks();
                        manager.removeTask(readId(scanner));
                        System.out.println("Task removed.");
                        break;
                    case "3":
                        manager.showPendingTasks();
                        manager.completeTask(readId(scanner));
                        System.out.println("Task marked as completed.");
                        break;
                    case "4":
                        manager.showPendingTasks();
                        break;
                    case "5":
                        manager.showAllTasks();
                        break;
                    case "6":
                        saveInBackground(manager);
                        break;
                    case "0":
                        saveInBackground(manager);
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option, try again.");
                }
            } catch (TaskNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Error: please enter a valid number.");
            } finally {
                System.out.println(); // empty line to separate each action
            }
        }

        scanner.close();
        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println("1. Add task");
        System.out.println("2. Remove task");
        System.out.println("3. Mark task as completed");
        System.out.println("4. Show pending tasks");
        System.out.println("5. Show all tasks");
        System.out.println("6. Save tasks");
        System.out.println("0. Save and exit");
        System.out.print("Choose an option: ");
    }

    private static void addTask(TaskManager manager, Scanner scanner) {
        System.out.print("Task title: ");
        String title = scanner.nextLine().trim();
        if (title.isEmpty()) {
            System.out.println("The title cannot be empty.");
            return;
        }

        System.out.print("Due date (press Enter to skip): ");
        String dueDate = scanner.nextLine().trim();

        if (dueDate.isEmpty()) {
            manager.addTask(title);
        } else {
            manager.addTask(title, dueDate);
        }
        System.out.println("Task added.");
    }

    private static int readId(Scanner scanner) {
        System.out.print("Enter the task ID: ");
        return Integer.parseInt(scanner.nextLine().trim());
    }

    // Runs the saving in a separate thread and waits until it finishes
    private static void saveInBackground(TaskManager manager) {
        Thread saver = new Thread(new AutoSaver(manager));
        saver.start();
        try {
            saver.join();
        } catch (InterruptedException e) {
            System.out.println("Saving was interrupted.");
        }
    }
}
