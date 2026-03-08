package org.example;

import org.example.FileManager;
import org.example.Task;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TaskManager {
    private List<Task> tasks;
    private int nextId;
    private final FileManager fileManager;

    public TaskManager() {
        this.fileManager = new FileManager();
        this.tasks = fileManager.loadTasks();
        this.nextId = tasks.isEmpty() ? 1 : tasks.get(tasks.size() - 1).getId() + 1;
    }

    public void addTask(String title, String description) {
        Task task = new Task(nextId++, title, description, "Pending");
        tasks.add(task);
        fileManager.saveTasks(tasks);
        System.out.println("Task added successfully.");
    }

    public void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }

        System.out.println("ID | Title | Description | Status");
        System.out.println("-----------------------------------");
        for (Task task : tasks) {
            System.out.println(task.getId() + " | " + task.getTitle() + " | " +
                    task.getDescription() + " | " + task.getStatus());
        }
    }

    public void markCompleted(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                if ("Completed".equals(task.getStatus())) {
                    System.out.println("Task is already completed.");
                } else {
                    task.setStatus("Completed");
                    fileManager.saveTasks(tasks);
                    System.out.println("Task marked as completed.");
                }
                return;
            }
        }
        System.out.println("Task with ID " + id + " not found.");
    }

    public void deleteTask(int id) {
        boolean removed = tasks.removeIf(task -> task.getId() == id);
        if (removed) {
            fileManager.saveTasks(tasks);
            System.out.println("Task deleted successfully.");
        } else {
            System.out.println("Task with ID " + id + " not found.");
        }
    }

    public void saveTasksManually() {
        fileManager.saveTasks(tasks);
        System.out.println("Tasks have been saved manually.");
    }

    public void editTask(int id, Scanner scanner) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                System.out.println("Current task:");
                System.out.println("Title: " + task.getTitle());
                System.out.println("Description: " + task.getDescription());

                System.out.print("Enter new title (or press Enter to keep current): ");
                String newTitle = scanner.nextLine().trim();
                if (!newTitle.isEmpty()) {
                    task.setTitle(newTitle);
                }

                System.out.print("Enter new description (or press Enter to keep current): ");
                String newDesc = scanner.nextLine().trim();
                if (!newDesc.isEmpty()) {
                    task.setDescription(newDesc);
                }

                fileManager.saveTasks(tasks);
                System.out.println("Task updated successfully.");
                return;
            }
        }
        System.out.println("Task with ID " + id + " not found.");
    }
}
