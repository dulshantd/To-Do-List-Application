/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dsa;

/**
 *
 * @author ASUS
 */

import java.util.ArrayDeque;
import java.util.Deque;
import model.Task;

public class TaskUndoStack {
    private final Deque<Task> deletedTasks;

    public TaskUndoStack() {
        this.deletedTasks = new ArrayDeque<>();
    }

    public void pushDeleted(Task task) {
        deletedTasks.push(task.copy());
    }

    public Task popDeleted() {
        if (deletedTasks.isEmpty()) {
            return null;
        }
        return deletedTasks.pop();
    }

    public boolean isEmpty() {
        return deletedTasks.isEmpty();
    }
}
