# Interactive BST & AVL Tree Visualizer

A comprehensive, Java-based desktop application for visualizing Binary Search Trees (BST) and self-balancing AVL Trees. Built from scratch using Java Swing and custom `Graphics2D` rendering, this tool helps visualize complex tree data structures, traversal algorithms, and automated balancing rotations in real-time.

## ✨ Key Features

*   **Dynamic Visualizations:** Watch nodes auto-layout flawlessly as you insert and delete values.
*   **AVL Self-Balancing Engine:** Toggle AVL mode to watch the tree automatically perform Left, Right, Left-Right, and Right-Left rotations to maintain an optimal height of *O(log n)*.
*   **Search Path Animations:** Step-by-step color-coded animations highlighting the search path (O(h) time complexity visualizer).
*   **State Management (Undo/Redo):** Complete action history utilizing deep-copy Object cloning and Stack data structures to revert and reapply structural changes.
*   **Advanced Statistics:** Real-time calculation of tree height, diameter, leaf node count, internal nodes, and balance checks.
*   **Modern UI/UX:** Features a dark/light mode toggle with smooth gradient backgrounds and anti-aliased graphics.
*   **Image Export:** Export the current state of the canvas directly to a PNG file.

## 🏗️ Architecture

This project strictly adheres to the **Model-View-Controller (MVC)** architectural pattern to ensure clean separation of concerns:
*   **Model (`model/`)**: Contains the core computer science logic, including the `Node` structure, `BST` algorithms, AVL rotation mathematics, and deep-copy state cloning.
*   **View (`ui/`, `util/`)**: Handles all `javax.swing` components, recursive coordinate mapping (`TreeLayout`), and `Graphics2D` rendering.
*   **Controller (`controller/`)**: The `BSTController` acts as the single source of truth, orchestrating all user inputs, managing the `Undo`/`Redo` stacks, and updating the View.

## 🚀 Getting Started

### Prerequisites
*   Java Development Kit (JDK) 8 or higher installed on your machine.
*   No external build tools (Maven/Gradle) or dependencies are required.

### Compilation & Execution
1. Clone this repository to your local machine.
2. Open your terminal or command prompt and navigate to the root directory of the project.
3. Compile the Java files into a `bin` directory:
   ```bash
   javac src/model/*.java src/util/*.java src/controller/*.java src/ui/*.java src/Main.java -d bin
4. Run the application: 
   ```bash
   java -cp bin Main

🎮 Usage Guide
Add/Delete: Enter an integer in the text field and click the respective buttons to modify the tree.

Search: Enter an integer and click search to trigger the node-traversal animation.

Random Tree: Instantly generates a random BST with 5 to 14 nodes.

Traversals: Click any traversal button (Inorder, Preorder, Postorder, Level Order) to print the array representation at the bottom of the screen.

Standard BST vs AVL Mode: Use the toggle button at the top right to switch on AVL balancing. Any newly inserted nodes (or deleted nodes) will trigger automatic height-adjusting rotations.

👨‍💻 Author
Sarim Ali
Software Engineering & Development