package org.example;

import java.util.List;

public class TaskManager {
    private final List<Task> tasks;
    private int nextId;
    private final FileManager fileManager;

    public TaskManager() {
        this.fileManager = new FileManager();
        this.tasks = fileManager.loadTasks();
        this.nextId = getNextId();
    }

    public void addTask(String title, String description) {
        if (title == null || title.isBlank()) {
            System.out.println("Title cannot be empty.");
            return;
        }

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
        Task task = findTaskById(id);

        if (task == null) {
            System.out.println("Task with ID " + id + " not found.");
            return;
        }

        if ("Completed".equals(task.getStatus())) {
            System.out.println("Task is already completed.");
        } else {
            task.setStatus("Completed");
            fileManager.saveTasks(tasks);
            System.out.println("Task marked as completed.");
        }
    }

    public void deleteTask(int id) {
        Task task = findTaskById(id);

        if (task == null) {
            System.out.println("Task with ID " + id + " not found.");
            return;
        }

        tasks.remove(task);
        fileManager.saveTasks(tasks);
        System.out.println("Task deleted successfully.");
    }

    public void saveTasksManually() {
        fileManager.saveTasks(tasks);
        System.out.println("Tasks have been saved manually.");
    }

    public void editTask(int id, String newTitle, String newDesc) {
        Task task = findTaskById(id);

        if (task == null) {
            System.out.println("Task with ID " + id + " not found.");
            return;
        }

        if (!newTitle.isEmpty()) {
            task.setTitle(newTitle);
        }

        if (!newDesc.isEmpty()) {
            task.setDescription(newDesc);
        }

        fileManager.saveTasks(tasks);
        System.out.println("Task updated successfully.");
    }

    private Task findTaskById(int id) {
        return tasks.stream()
                .filter(task -> task.getId() == id)
                .findFirst()
                .orElse(null);
    }

    private int getNextId() {
        int maxId = 0;

        for (Task task : tasks) {
            if (task.getId() > maxId) {
                maxId = task.getId();
            }
        }

        return maxId + 1;
    }
}