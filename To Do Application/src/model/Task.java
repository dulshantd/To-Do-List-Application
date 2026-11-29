/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ASUS
 */

import java.time.LocalDate;

public class Task implements Comparable<Task> {
    private final String id;
    private String title;
    private int priority; // 1 = High (Urgent), 2 = Medium, 3 = Low
    private LocalDate dueDate;
    private boolean completed;

    public Task(String id, String title, int priority, LocalDate dueDate) {
        this.id = id;
        this.title = title;
        this.priority = priority;
        this.dueDate = dueDate;
        this.completed = false;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public String getPriorityLabel() {
        return switch (priority) {
            case 1 -> "High";
            case 2 -> "Medium";
            default -> "Low";
        };
    }

    @Override
    public int compareTo(Task other) {
        
        if (this.priority != other.priority) {
            return Integer.compare(this.priority, other.priority);
        }
       
        return this.dueDate.compareTo(other.dueDate);
    }

    public Task copy() {
        Task clone = new Task(this.id, this.title, this.priority, this.dueDate);
        clone.setCompleted(this.completed);
        return clone;
    }
}