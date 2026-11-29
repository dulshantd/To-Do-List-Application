/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dsa;

/**
 *
 * @author ASUS
 */

import java.util.ArrayList;
import java.util.List;
import model.Task;

public class TaskSinglyLinkedList {

    private static class Node {
        Task data;
        Node next;

        Node(Task data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;

    public TaskSinglyLinkedList() {
        this.head = null;
    }

    // Singly Linked List එකේ අගට (tail) task එකක් insert කිරීම
    public void insert(Task task) {
        Node newNode = new Node(task);
        if (head == null) {
            head = newNode;
            return;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    // ID එක අනුව node එක සොයා delete කිරීම
    public Task deleteById(String id) {
        if (head == null) {
            return null;
        }

        if (head.data.getId().equals(id)) {
            Task removed = head.data;
            head = head.next;
            return removed;
        }

        Node prev = head;
        Node current = head.next;
        while (current != null) {
            if (current.data.getId().equals(id)) {
                Task removed = current.data;
                prev.next = current.next;
                return removed;
            }
            prev = current;
            current = current.next;
        }
        return null;
    }

    // ID හෝ Title keyword එකෙන් Singly Linked List එක traverse කර search කිරීම
    public List<Task> search(String keyword) {
        List<Task> matches = new ArrayList<>();
        String query = keyword == null ? "" : keyword.trim().toLowerCase();

        Node current = head;
        while (current != null) {
            boolean idMatch = current.data.getId().toLowerCase().contains(query);
            boolean titleMatch = current.data.getTitle().toLowerCase().contains(query);
            if (query.isEmpty() || idMatch || titleMatch) {
                matches.add(current.data);
            }
            current = current.next;
        }
        return matches;
    }

    // Singly Linked List එකෙන් task එක සොයා completed status එක update කිරීම
    public boolean markCompleted(String id, boolean completed) {
        Node current = head;
        while (current != null) {
            if (current.data.getId().equals(id)) {
                current.data.setCompleted(completed);
                return true;
            }
            current = current.next;
        }
        return false;
    }

    // UI එකට පෙන්වීමට list එකේ සියලුම tasks ලබා ගැනීම
    public List<Task> getAllTasks() {
        List<Task> tasks = new ArrayList<>();
        Node current = head;
        while (current != null) {
            tasks.add(current.data);
            current = current.next;
        }
        return tasks;
    }
}
