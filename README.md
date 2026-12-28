# Binary Tree Visualizer

A Java-based desktop application for visualizing a **Binary Search Tree (BST)** through an interactive graphical user interface.

This project was developed as part of my programming and data structures coursework using **Java 21** and **Eclipse IDE**.

## Features

- **Insert:** Add integer values to the Binary Search Tree.
- **Delete:** Remove nodes while maintaining BST properties.
- **Search:** Find values in the tree and highlight matching nodes in Sky Blue.
- **Visual Feedback:** Display messages for successful and unsuccessful searches.
- **Interactive GUI:** Visualize the Binary Search Tree through a graphical interface.

## Download

Download the latest version of Binary Tree Visualizer:

[Download BinaryTreeVisualizer.jar](https://github.com/glaizapenero/binary-tree-visualizer/releases/latest)

**Requirements:** Java 21 or a compatible Java runtime environment.

## Technologies Used

- **Programming Language:** Java 21
- **GUI Framework:** Java Swing / AWT
- **IDE:** Eclipse IDE
- **Version Control:** Git & GitHub

## Project Structure

```text
binary-tree-visualizer/
├── src/
│   └── com/
│       └── mycompany/
│           └── binarytreegui2/
│               ├── BinarySearchTree.java
│               ├── BinaryTreeGUI2.java
│               ├── Node.java
│               └── TreePanel.java
├── binary-tree-visualizer.png
├── .classpath
├── .project
└── README.md
```

## Source Code Overview

| File | Responsibility |
| :--- | :--- |
| `BinarySearchTree.java` | Core Binary Search Tree data structure and tree operations |
| `BinaryTreeGUI2.java` | Application entry point and main graphical user interface |
| `Node.java` | Individual tree node representation and data model |
| `TreePanel.java` | Custom drawing panel that renders the BST visually |

## Application Preview

![Binary Tree Visualizer](binary-tree-visualizer.png)

## Getting Started

### Prerequisites

- **Java Development Kit (JDK) 21** or a compatible Java environment
- **Eclipse IDE** (recommended)

### Running the Project from Source Code

1. Clone the repository or download it as a ZIP file.

   ```bash
   git clone https://github.com/glaizapenero/binary-tree-visualizer.git
   ```

2. Open **Eclipse IDE** and go to **File > Import > General > Existing Projects into Workspace**.
3. Select the cloned `binary-tree-visualizer` folder and click **Finish**.
4. Ensure the project build path is configured to use **JDK 21**.
5. Navigate to `src/com/mycompany/binarytreegui2/BinaryTreeGUI2.java`.
6. Right-click `BinaryTreeGUI2.java` and select **Run As > Java Application**.

### Running the Downloaded JAR File

1. Download `BinaryTreeVisualizer.jar` from the [latest GitHub Release](https://github.com/glaizapenero/binary-tree-visualizer/releases/latest).
2. Make sure Java 21 or a compatible Java runtime is installed.
3. Double-click `BinaryTreeVisualizer.jar` to launch the application.

## Learning Objectives

- Apply **Data Structures and Algorithms** concepts in a practical application.
- Implement **Binary Search Tree (BST)** operations and traversal logic.
- Practice **Object-Oriented Programming (OOP)** principles in Java.
- Build custom rendering and interactive layouts with **Java GUI development**.
- Organize a multi-class Java project cleanly into packages.

## Author

**Glaiza Peñero**

IT Student

- **GitHub:** [@glaizapenero](https://github.com/glaizapenero)
