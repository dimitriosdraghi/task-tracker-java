import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static ArrayList<Task> tasks = new ArrayList<>();
    private static int nextId = 1;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("Welcome to TaskTracker!");

        while (running) {
            displayMenu();
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addTask(scanner);
                    break;
                case "2":
                    markTaskCompleted(scanner);
                    break;
                case "3":
                    viewTasks();
                    break;
                case "4":
                    System.out.println("Exit");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
            System.out.println();
        }

        scanner.close();
        System.out.println("Goodbye!");
    }

    private static void addTask(Scanner scanner) {
        System.out.print("Enter task title: ");
        String title = scanner.nextLine().trim();
        Task newTask = new Task(nextId, title);
        tasks.add(newTask);
        System.out.println("Task added with ID: " + nextId);
        nextId++;
    }

    private static void markTaskCompleted(Scanner scanner) {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }
        System.out.print("Enter task ID: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            Task task = findTaskById(id);
            if (task != null) {
                task.markCompleted();
                System.out.println("Task marked as completed.");
            } else {
                System.out.println("Task not found.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid ID.");
        }
    }

    private static void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }
        System.out.println("--- Your Tasks ---");
        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    private static Task findTaskById(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }

    private static void displayMenu() {
        System.out.println("--- TaskTracker Menu ---");
        System.out.println("1. Add task");
        System.out.println("2. Mark task as completed");
        System.out.println("3. View tasks");
        System.out.println("4. Exit");
    }
}