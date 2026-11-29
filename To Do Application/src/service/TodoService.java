/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

/**
 *
 * @author ASUS
 */
import dsa.TaskSinglyLinkedList;
import java.time.LocalDate;
import java.util.List;
import model.Task;

public class TodoService {
    private final TaskSinglyLinkedList taskList;
    private int taskCounter;

    public TodoService() {
        this.taskList = new TaskSinglyLinkedList();
        this.taskCounter = 0;
    }

    public Task addTask(String title, int priority, LocalDate dueDate) {
        taskCounter++;
        String id = String.format("T-%03d", taskCounter); // T-001, T-002, T-003...
        Task task = new Task(id, title, priority, dueDate);
        taskList.insert(task);
        return task;
    }

    public Task deleteTask(String id) {
        return taskList.deleteById(id);
    }

    public List<Task> searchTasks(String keyword) {
        return taskList.search(keyword);
    }

    public boolean markCompleted(String id, boolean completed) {
        return taskList.markCompleted(id, completed);
    }

    public List<Task> getAllTasks() {
        return taskList.getAllTasks();
    }
}