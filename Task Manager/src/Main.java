import java.util.ArrayList;
import java.util.Scanner;


public class Main {

    private static ArrayList<Task> tasks = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

public static void main(String[] args) {
    boolean running = true;

    while (running) {
        System.out.println("\n=== Task Manager ===");
        System.out.println("1. Add Task");
        System.out.println("2. View Tasks");
        System.out.println("3. Complete Task");
        System.out.println("4. Delete Task");
        System.out.println("5. Exit");
        System.out.println("Choose an option: ");

        int choice = scanner.nextInt();
        scanner.nextLine();   // clear buffer

        switch (choice) {
            case 1:
                addTask();
                break;
            case 2:
                viewTasks();
                break;
            case 3:
                completeTask();
                break;
            case 4:
                deleteTask();
                break;
            case 5:
                running = false;
                break;
            default:
                System.out.println("invalid choice.");

        }

    }

    System.out.println("Exiting Task Manager.");
}

private static void addTask() {
    System.out.print("Enter task description: ");
    String description = scanner.nextLine();
    tasks.add(new Task(description));
    System.out.println ("task added.");
}

private static void viewTasks() {
    if (tasks.isEmpty()) {
        System.out.println("No tasks available.");
        return;
    }

    for (int i = 0; i < tasks.size(); i++) {
        System.out.println(i + ". " + tasks.get(i));
    }
}

private static void completeTask() {
    viewTasks();
    System.out.print("Enter task number to complete: ");
    int index = scanner.nextInt();

    if (index >= 0 && index < tasks.size()) {
        tasks.get(index).markAsCompleted();
        System.out.println("Task marked as completed.");
    } else {
        System.out.println("Invalid task number.");
    }
    }

    private static void deleteTask() {
        viewTasks();
        System.out.print("Enter task number to delete: ");
        int index = scanner.nextInt();

        if (index >= 0 && index < tasks.size()) {
            tasks.remove(index);
            System.out.println("Task deleted.");
        } else {
            System.out.println("INvalid task number.");
        }
        }
    }
