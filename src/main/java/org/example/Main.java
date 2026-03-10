package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Student Task Manager ===");
            System.out.println("1. Add task");
            System.out.println("2. List tasks");
            System.out.println("3. Mark task as completed");
            System.out.println("4. Delete task");
            System.out.println("5. Edit task");
            System.out.println("6. Save tasks to file");
            System.out.println("7. Exit");
            System.out.print("Choose option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Enter title: ");
                    String title = scanner.nextLine().trim();
                    System.out.print("Enter description: ");
                    String desc = scanner.nextLine().trim();
                    manager.addTask(title, desc);
                    break;

                case "2":
                    manager.listTasks();
                    break;

                case "3":
                    Integer completeId = readTaskId(scanner, "Enter task ID to complete: ");
                    if (completeId != null) {
                        manager.markCompleted(completeId);
                    }
                    break;

                case "4":
                    Integer deleteId = readTaskId(scanner, "Enter task ID to delete: ");
                    if (deleteId != null) {
                        manager.deleteTask(deleteId);
                    }
                    break;

                case "5":
                    Integer editId = readTaskId(scanner, "ID to edit: ");
                    if (editId != null) {
                        System.out.print("New title: ");
                        String newTitle = scanner.nextLine().trim();

                        System.out.print("New description: ");
                        String newDesc = scanner.nextLine().trim();

                        manager.editTask(editId, newTitle, newDesc);
                    }
                    break;

                case "6":
                    manager.saveTasksManually();
                    break;

                case "7":
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static Integer readTaskId(Scanner scanner, String message) {
        System.out.print(message);

        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID. Please enter a number.");
            return null;
        }
    }
}