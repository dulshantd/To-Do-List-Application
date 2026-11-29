/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dsa;

/**
 *
 * @author ASUS
 */

import java.util.PriorityQueue;
import model.Task;

public class TaskPriorityQueue {
    private final PriorityQueue<Task> heap;

    public TaskPriorityQueue() {
        this.heap = new PriorityQueue<>();
    }

    public void addTask(Task task) {
        if (!task.isCompleted()) {
            heap.offer(task);
        }
    }

    public void removeTask(Task task) {
        heap.remove(task);
    }

    public Task peekNextUrgent() {
        while (!heap.isEmpty() && heap.peek().isCompleted()) {
            heap.poll();
        }
        return heap.peek();
    }

    public void clear() {
        heap.clear();
    }
}

