public class Task {
    private int id;
    private String title;
    private String dueDate;
    private String priority;
    private boolean isCompleted;

    public Task(int id, String title, String dueDate, String priority) {
        this.id = id;
        this.title = title;
        this.dueDate = dueDate;
        this.priority = priority;
        this.isCompleted = false;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDueDate() { return dueDate; }
    public String getPriority() { return priority; }
    public boolean isCompleted() { return isCompleted; }

    public void setTitle(String title) { this.title = title; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }
    public void setPriority(String priority) { this.priority = priority; }
    public void markCompleted() { this.isCompleted = true; }

    @Override
    public String toString() {
        return String.format("[%d] %s | Due: %s | Priority: %s | %s",
                id, title, dueDate, priority,
                (isCompleted ? "✅ Completed" : "⏳ Pending"));
    }
}
