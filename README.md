<!-- Animated Waving Header -->
<div align="center">
  <img src="https://capsule-render.vercel.app/api?type=waving&color=0:0F172A,50:1E40AF,100:3B82F6&height=200&section=header&text=To-Do%20List%20Application&fontSize=42&fontColor=FFFFFF&animation=twinkling&fontAlignY=38&desc=Java%20DSA%20%2B%20Swing%20Desktop%20App%20|%20Singly%20Linked%20List&descAlignY=58&descSize=16" width="100%" alt="Header Banner" />

  <!-- Animated Typing Header -->
  <img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=600&size=24&pause=1000&color=3B82F6&center=true&vCenter=true&width=700&lines=Java+DSA+%2B+Swing+Desktop+Application;Powered+by+a+Custom+Singly+Linked+List;Insert+%E2%80%A2+Search+%E2%80%A2+Complete+%E2%80%A2+Delete+in+Real+Time" alt="Typing SVG" />

  <p>
    <strong>A sleek, dark-themed Java Swing desktop To-Do List application built from scratch using a custom Singly Linked List data structure.</strong>
  </p>

  <!-- Tech Stack Badges -->
  <p>
    <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java" />
    <img src="https://img.shields.io/badge/Java_Swing-007396?style=for-the-badge&logo=java&logoColor=white" alt="Swing" />
    <img src="https://img.shields.io/badge/Data_Structure-Singly_Linked_List-3B82F6?style=for-the-badge" alt="DSA" />
    <img src="https://img.shields.io/badge/Apache_NetBeans-1B6AC6?style=for-the-badge&logo=apachenetbeanside&logoColor=white" alt="NetBeans" />
    <img src="https://img.shields.io/badge/Architecture-MVC_Layered-10B981?style=for-the-badge" alt="MVC" />
  </p>

  <p>
    <a href="#-overview">Overview</a> •
    <a href="#-features">Features</a> •
    <a href="#-data-structure--complexity">DSA & Complexity</a> •
    <a href="#-project-architecture">Architecture</a> •
    <a href="#-getting-started">Getting Started</a> •
    <a href="#-author">Author</a>
  </p>

  <!-- Animated Divider -->
  <img src="https://user-images.githubusercontent.com/73097560/115834477-dbab4500-a447-11eb-908a-139a6edaec5c.gif" width="100%" alt="Animated Divider" />
</div>

## 📌 Overview

This project demonstrates how core **Data Structures and Algorithms (DSA)** concepts integrate cleanly with a **Java Swing** graphical user interface. Instead of relying on built-in dynamic arrays, all task operations—**inserting, deleting, searching, and marking tasks as completed**—are implemented from scratch using a **Singly Linked List** (`Node`, `head`, `next` pointers) within a layered MVC-style architecture.

<!-- Animated Linked List Flow Terminal -->
<div align="center">
  <img src="https://readme-typing-svg.demolab.com?font=JetBrains+Mono&weight=500&size=15&duration=2500&pause=1200&color=38BDF8&background=0F172A&center=true&vCenter=true&width=720&height=50&lines=HEAD+%E2%9E%94+%5BT-001+%7C+Pending%5D+%E2%9E%94+%5BT-002+%7C+Completed%5D+%E2%9E%94+%5BT-003+%7C+Pending%5D+%E2%9E%94+NULL;prev.next+%3D+current.next++%2F%2F+Node+deleted+cleanly;Task+added+to+tail+%E2%9C%94++Auto-ID%3A+T-004" alt="Live Linked List Flow" />
</div>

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

<div align="center">
  <img src="https://user-images.githubusercontent.com/73097560/115834477-dbab4500-a447-11eb-908a-139a6edaec5c.gif" width="100%" alt="Animated Divider" />
</div>

## ⚙️ Data Structure & Complexity

All operations in `TaskSinglyLinkedList.java` operate directly on custom linked list nodes:

| Operation | Method | DSA Mechanism | Time Complexity |
| :--- | :--- | :--- | :---: |
| **Insert Task** | `insert(Task)` | Traverse to tail and link new `Node` | `O(n)` |
| **Delete Task** | `deleteById(String)` | Pointer bypass (`prev.next = current.next`) | `O(n)` |
| **Search Task** | `search(String)` | Linear traversal matching ID/title | `O(n)` |
| **Mark Complete** | `markCompleted(String, boolean)` | Node lookup & state mutation | `O(n)` |
| **Display All** | `getAllTasks()` | Full traversal to populate `JTable` | `O(n)` |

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
