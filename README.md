<div align="center">

  <!-- Animated Typing Header -->
  <img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=600&size=28&pause=1000&color=3B82F6&center=true&vCenter=true&width=650&lines=To-Do+List+Application;Java+DSA+%2B+Swing+Desktop+App;Powered+by+Singly+Linked+List" alt="Typing SVG" />

  <p>
    <strong>A sleek, dark-themed Java Swing desktop To-Do List application built using a custom Singly Linked List data structure.</strong>
  </p>

  <!-- Tech Stack Badges -->
  <p>
    <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java" />
    <img src="https://img.shields.io/badge/Java_Swing-007396?style=for-the-badge&logo=java&logoColor=white" alt="Swing" />
    <img src="https://img.shields.io/badge/Data_Structure-Singly_Linked_List-3B82F6?style=for-the-badge" alt="DSA" />
    <img src="https://img.shields.io/badge/Apache_NetBeans-1B6AC6?style=for-the-badge&logo=apachenetbeanside&logoColor=white" alt="NetBeans" />
  </p>

  <p>
    <a href="#-features">Features</a> •
    <a href="#-data-structure--complexity">DSA & Complexity</a> •
    <a href="#-project-architecture">Architecture</a> •
    <a href="#-getting-started">Getting Started</a>
  </p>

</div>

---

## 📌 Overview

This project demonstrates how core **Data Structures and Algorithms (DSA)** concepts integrate cleanly with a **Java Swing** graphical user interface. Instead of relying on built-in dynamic arrays, all task operations—**inserting, deleting, searching, and marking tasks as completed**—are implemented from scratch using a **Singly Linked List** (`Node`, `head`, `next` pointers) within a layered MVC-style architecture.

---

## ✨ Features

<table>
  <tr>
    <td width="50%">
      <h3>➕ Insert Task</h3>
      <p>Appends a new task node to the tail of the Singly Linked List with auto-generated sequential IDs (<code>T-001</code>, <code>T-002</code>...), priority levels, and due dates.</p>
    </td>
    <td width="50%">
      <h3>🔍 Search Task</h3>
      <p>Traverses the linked list node-by-node to filter tasks in real time by <strong>Task ID</strong> or <strong>Title keyword</strong>.</p>
    </td>
  </tr>
  <tr>
    <td width="50%">
      <h3>✅ Mark Completed</h3>
      <p>Locates the target node in the list and updates its completion state from <code>Pending</code> to <code>Completed</code> with color-coded status feedback.</p>
    </td>
    <td width="50%">
      <h3>🗑️ Delete Task</h3>
      <p>Unlinks and removes the selected task node cleanly by re-routing <code>head</code> and <code>next</code> pointers.</p>
    </td>
  </tr>
</table>

---

## ⚙️ Data Structure & Complexity

All operations in `TaskSinglyLinkedList.java` operate directly on custom linked list nodes:

| Operation | Method | DSA Mechanism | Time Complexity |
| :--- | :--- | :--- | :---: |
| **Insert Task** | `insert(Task)` | Traverse to tail and link new `Node` | $O(n)$ |
| **Delete Task** | `deleteById(String)` | Pointer bypass (`prev.next = current.next`) | $O(n)$ |
| **Search Task** | `search(String)` | Linear traversal matching ID/title | $O(n)$ |
| **Mark Complete** | `markCompleted(String, boolean)` | Node lookup & state mutation | $O(n)$ |
| **Display All** | `getAllTasks()` | Full traversal to populate `JTable` | $O(n)$ |

---

## 📂 Project Architecture

```text
TodoDsaSwing/
└── src/
    ├── model/
    │   └── Task.java                  # Task entity (ID, Title, Priority, Due Date, Status)
    ├── dsa/
    │   └── TaskSinglyLinkedList.java  # Custom Singly Linked List implementation
    ├── service/
    │   └── TodoService.java           # Business logic & sequential ID generator (T-001...)
    └── ui/
        ├── TodoMainFrame.java         # Dark-themed Swing JFrame & custom renderers
        └── TaskTableModel.java        # AbstractTableModel bridge for JTable
