import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaskManager manager = new TaskManager();

        try {
            manager.loadTasks();
        } catch (Exception e) {
            System.out.println("Error loading tasks: " + e.getMessage());
        }

        while (true) {
            System.out.println("\n--- Task Manager ---");
            System.out.println("1. Add Task");
            System.out.println("2. Delete Task");
            System.out.println("3. Mark Task Complete");
            System.out.println("4. List All Tasks");
            System.out.println("5. List Completed Tasks");
            System.out.println("6. List Pending Tasks");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter description: ");
                        String desc = sc.nextLine();
                        manager.addTask(new Task(manager.getNextId(), desc));
                        break;
                    case 2:
                        System.out.print("Enter task ID to delete: ");
                        manager.deleteTask(sc.nextInt());
                        break;
                    case 3:
                        System.out.print("Enter task ID to mark complete: ");
                        manager.markTaskComplete(sc.nextInt());
                        break;
                    case 4:
                        manager.listTasks();
                        break;
                    case 5:
                        manager.listCompletedTasks();
                        break;
                    case 6:
                        manager.listPendingTasks();
                        break;
                    case 7:
                        manager.saveTasks();
                        System.out.println("Tasks saved. Exiting...");
                        sc.close();
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
