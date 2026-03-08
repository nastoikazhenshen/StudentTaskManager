package org.example;

import org.example.TaskManager;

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
            System.out.println("5. Edit task");          // ← новый
            System.out.println("6. Save tasks to file");  // ← новый (ручное сохранение)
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
                    System.out.print("Enter task ID to complete: ");
                    try {
                        int id = Integer.parseInt(scanner.nextLine().trim());
                        manager.markCompleted(id);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID. Please enter a number.");
                    }
                    break;

                case "4":
                    System.out.print("Enter task ID to delete: ");
                    try {
                        int id = Integer.parseInt(scanner.nextLine().trim());
                        manager.deleteTask(id);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID. Please enter a number.");
                    }
                    break;

                case "5":
                    System.out.print("Enter task ID to edit: ");
                    try {
                        int id = Integer.parseInt(scanner.nextLine().trim());
                        manager.editTask(id, scanner);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID. Please enter a number.");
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
}