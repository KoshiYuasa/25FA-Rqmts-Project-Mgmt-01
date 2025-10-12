import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    public void addTask(String title, String dueDate, String priority) {
        Task task = new Task(nextId++, title, dueDate, priority);
        tasks.add(task);
        System.out.println("✅ Task added successfully!");
    }

    public void editTask(int id, String title, String dueDate, String priority) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.setTitle(title);
                task.setDueDate(dueDate);
                task.setPriority(priority);
                System.out.println("✏️ Task updated!");
                return;
            }
        }
        System.out.println("⚠️ Task not found.");
    }

    public void deleteTask(int id) {
        tasks.removeIf(t -> t.getId() == id);
        System.out.println("🗑️ Task deleted (if existed).");
    }

    public void markCompleted(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.markCompleted();
                System.out.println("🎉 Task marked as completed!");
                return;
            }
        }
        System.out.println("⚠️ Task not found.");
    }

    public void showAllTasks() {
        System.out.println("\n--- All Tasks ---");
        for (Task task : tasks) System.out.println(task);
        if (tasks.isEmpty()) System.out.println("(No tasks)");
    }

    public void showReport() {
        long completed = tasks.stream().filter(Task::isCompleted).count();
        long pending = tasks.size() - completed;
        System.out.println("\n📊 --- Report ---");
        System.out.println("Total tasks: " + tasks.size());
        System.out.println("Pending: " + pending);
        System.out.println("Completed: " + completed);
    }
}
