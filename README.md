# Java Task Manager 📝

A simple **console-based Task Manager** built in Java.  
This project demonstrates **Object-Oriented Programming (OOP)** concepts, **file handling**, and basic CRUD operations.  
Tasks are stored persistently in a text file (`tasks.txt`), so they remain available between program runs.

---

## 🚀 Features
- Add new tasks
- View all tasks
- Delete tasks
- Persistent storage using file handling
- Clean object-oriented design with `Task` and `TaskManager` classes

---

## 📂 Project Structure
java-task-manager/  
│   
├── Main.java # Entry point of the application   
├── Task.java # Represents a single task (id, description, status)   
├── TaskManager.java # Handles task operations (add, list, delete)   
├── tasks.txt # Stores tasks persistently   
└── README.md # Project documentation  

---

## ⚙️ How It Works
1. **Main.java** runs the console interface.
2. **TaskManager.java** manages the list of tasks and interacts with `tasks.txt`.
3. **Task.java** defines the structure of a task (fields + methods).
4. Tasks are saved to and loaded from `tasks.txt`.

---

## ▶️ Usage
Compile and run the project:

bash
javac Main.java Task.java TaskManager.java
java Main 

Sample interaction:
1. Add Task
2. View Tasks
3. Delete Task
4. Exit
Enter choice: 1
Enter task description: Finish Java project
Task added successfully!


