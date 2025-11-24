import java.util.ArrayList;
import java.io.*;

public class TaskManager {
    private ArrayList<Task> tasks = new ArrayList<>();

    // Add a new task
    public void addTask(Task task) { tasks.add(task); }

    // Delete a task by ID
    public void deleteTask(int id) {
        tasks.removeIf(t -> t.getId() == id);
    }

    // Mark a task as complete
    public void markTaskComplete(int id) {
        for (Task t : tasks) {
            if (t.getId() == id) {
                t.markComplete();
                break;
            }
        }
    }

    // List all tasks
    public void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
        } else {
            for (Task t : tasks) System.out.println(t);
        }
    }

    // List completed tasks
    public void listCompletedTasks() {
        for (Task t : tasks) if (t.isCompleted()) System.out.println(t);
    }

    // List pending tasks
    public void listPendingTasks() {
        for (Task t : tasks) if (!t.isCompleted()) System.out.println(t);
    }

    // Save tasks to file
    public void saveTasks() throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("tasks.txt"))) {
            for (Task t : tasks) {
                writer.write(t.getId() + "," + t.getDescription() + "," + t.isCompleted());
                writer.newLine();
            }
        }
    }

    // Load tasks from file
    public void loadTasks() throws IOException {
        tasks.clear();
        File file = new File("tasks.txt");
        if (!file.exists()) return; // no tasks yet

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                Task t = new Task(Integer.parseInt(parts[0]), parts[1]);
                if (Boolean.parseBoolean(parts[2])) t.markComplete();
                tasks.add(t);
            }
        }
    }

    // Get next ID (auto-increment style)
    public int getNextId() {
        return tasks.size() + 1;
    }
}
