import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

class Task {
    private String description;
    private boolean isCompleted;

    Task(String description) {
        this.description = description;
        this.isCompleted = false;
    }

    String getDescription() {
        return description;
    }

    boolean isCompleted() {
        return isCompleted;
    }

    void markCompleted() {
        this.isCompleted = true;
    }

    void updateDescription(String newDescription) {
        this.description = newDescription;
    }

}

public class Main {
    static void saveTasks(ArrayList<Task> tasks) {
        try (PrintWriter writer = new PrintWriter("tasks.txt")) {
            for (Task task : tasks) {
                writer.println(task.isCompleted() + "|" + task.getDescription());
            }
        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }

    static void loadTasks(ArrayList<Task> tasks) {
        File file = new File("tasks.txt");

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|", 2);

                if (parts.length == 2) {
                    Task task = new Task(parts[1]);

                    if (Boolean.parseBoolean(parts[0])) {
                        task.markCompleted();
                    }

                    tasks.add(task);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading tasks: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Task> tasks = new ArrayList<>();
        loadTasks(tasks);

        while (true) {
            System.out.println("\n===== STUDENT TASK MANAGER =====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Delete Task");
            System.out.println("4. Mark Task as Completed");
            System.out.println("5. Edit Task");
            System.out.println("6. Clear All Tasks");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                scanner.nextLine();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter task: ");
                    String description = scanner.nextLine().trim();

                    if (description.trim().isEmpty()) {
                        System.out.println("Task description cannot be empty.");
                        break;
                    }

                    Task newTask = new Task(description);
                    tasks.add(newTask);
                    saveTasks(tasks);

                    System.out.println("Task added successfully!");
                    break;

                case 2:
                    System.out.println("\nYour Tasks:");

                    if (tasks.isEmpty()) {
                        System.out.println("No tasks yet.");
                    } else {
                        for (int i = 0; i < tasks.size(); i++) {

                            Task currentTask = tasks.get(i);

                            String status = currentTask.isCompleted() ? "Completed" : "Pending";

                            System.out.println((i + 1) + ". " + currentTask.getDescription() + " [" + status + "]");
                        }
                    }
                    break;

                case 3:
                    if (tasks.isEmpty()) {
                        System.out.println("No tasks to delete.");
                        break;
                    }
                    System.out.print("Enter task number to delete: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Please enter a valid task number.");
                        scanner.nextLine();
                        break;
                    }

                    int taskNumber = scanner.nextInt();
                    if (taskNumber > 0 && taskNumber <= tasks.size()) {
                        tasks.remove(taskNumber - 1);
                        saveTasks(tasks);
                        System.out.println("Task deleted successfully!");
                    } else {
                        System.out.println("Invalid task number.");
                    }
                    break;

                case 4:
                    if (tasks.isEmpty()) {
                        System.out.println("No tasks to mark as completed.");
                        break;
                    }
                    System.out.print("Enter task number to mark as completed: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Please enter a valid task number.");
                        scanner.nextLine();
                        break;
                    }

                    taskNumber = scanner.nextInt();
                    if (taskNumber > 0 && taskNumber <= tasks.size()) {

                        Task selectedTask = tasks.get(taskNumber - 1);

                        if (selectedTask.isCompleted()) {
                            System.out.println("This task is already completed.");
                        } else {
                            selectedTask.markCompleted();
                            saveTasks(tasks);
                            System.out.println("Task marked as completed!");
                        }

                    } else {
                        System.out.println("Invalid task number.");
                    }
                    break;
                case 5:
                    if (tasks.isEmpty()) {
                        System.out.println("No tasks available to edit.");
                        break;
                    }

                    System.out.print("Enter task number to edit: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Please enter a valid task number.");
                        scanner.nextLine();
                        break;
                    }

                    taskNumber = scanner.nextInt();
                    scanner.nextLine();

                    if (taskNumber > 0 && taskNumber <= tasks.size()) {

                        System.out.print("Enter new task description: ");
                        String newDescription = scanner.nextLine().trim();

                        if (newDescription.trim().isEmpty()) {
                            System.out.println("Task description cannot be empty.");
                            break;
                        }

                        tasks.get(taskNumber - 1).updateDescription(newDescription);
                        saveTasks(tasks);

                        System.out.println("Task updated successfully!");

                    } else {
                        System.out.println("Invalid task number.");
                    }
                    break;
                case 6:
                    if (tasks.isEmpty()) {
                        System.out.println("There are no tasks to clear.");
                        break;
                    }

                    System.out.print("Are you sure you want to delete all tasks? (yes/no): ");
                    String confirmation = scanner.nextLine();

                    if (confirmation.equalsIgnoreCase("yes")) {
                        tasks.clear();
                        saveTasks(tasks);
                        System.out.println("All tasks cleared successfully!");
                    } else if (confirmation.equalsIgnoreCase("no")) {
                        System.out.println("Clear operation cancelled.");
                    } else {
                        System.out.println("Invalid input. Clear operation cancelled.");
                    }
                    break;
                case 7:
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}