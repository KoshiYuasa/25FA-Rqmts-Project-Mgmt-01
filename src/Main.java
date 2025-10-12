import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaskManager manager = new TaskManager();

        while (true) {
            System.out.println("\n==== Student Task Tracker ====");
            System.out.println("1. Add Task");
            System.out.println("2. Edit Task");
            System.out.println("3. Delete Task");
            System.out.println("4. Mark as Completed");
            System.out.println("5. View All Tasks");
            System.out.println("6. Generate Report");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine(); // buffer clear

            switch (choice) {
                case 1:
                    System.out.print("Enter task title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter due date (YYYY-MM-DD): ");
                    String date = sc.nextLine();
                    System.out.print("Enter priority (High/Medium/Low): ");
                    String priority = sc.nextLine();
                    manager.addTask(title, date, priority);
                    break;
                case 2:
                    System.out.print("Enter task ID to edit: ");
                    int idEdit = sc.nextInt(); sc.nextLine();
                    System.out.print("New title: ");
                    String newTitle = sc.nextLine();
                    System.out.print("New due date: ");
                    String newDate = sc.nextLine();
                    System.out.print("New priority: ");
                    String newPriority = sc.nextLine();
                    manager.editTask(idEdit, newTitle, newDate, newPriority);
                    break;
                case 3:
                    System.out.print("Enter task ID to delete: ");
                    int idDel = sc.nextInt();
                    manager.deleteTask(idDel);
                    break;
                case 4:
                    System.out.print("Enter task ID to mark completed: ");
                    int idDone = sc.nextInt();
                    manager.markCompleted(idDone);
                    break;
                case 5:
                    manager.showAllTasks();
                    break;
                case 6:
                    manager.showReport();
                    break;
                case 0:
                    System.out.println("👋 Exiting...");
                    return;
                default:
                    System.out.println("⚠️ Invalid choice.");
            }
        }
    }
}
