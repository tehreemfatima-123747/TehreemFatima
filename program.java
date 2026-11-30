import java.util.ArrayList;
import java.util.Scanner;

class Task {
    private String description;
    private boolean completed;
    private String dueDate;

    public Task(String newTask) {
        this.description = newTask;
        this.completed = false;
        this.dueDate = "No due date";
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String newText) {
        this.description = newText;
    }
    public boolean isCompleted() {
        return completed;
    }
    public void markCompleted() {
        this.completed = true;
    }
    public String getDueDate() {
        return dueDate;
    }
    public void setDueDate(String date) {
        this.dueDate = date;
    }
    public String toString() {
        String status = completed ? " [completed]" : "";
        return description + status + " | Due: " + dueDate;
    }
}
class TaskList {
    private ArrayList<Task> tasks = new ArrayList<>();

    public void addTask(String newTask) {
        tasks.add(new Task(newTask));
    }
    public boolean isEmpty() {
        return tasks.isEmpty();
    }
    public int size() {
        return tasks.size();
    }
    public boolean isValidNumber(int taskNumber) {
        return taskNumber >= 1 && taskNumber <= tasks.size();
    }
    public Task getTask(int taskNumber) {
        return tasks.get(taskNumber - 1);
    }
    public void removeTask(int taskNumber) {
        tasks.remove(taskNumber - 1);
    }
}
public class ToDoList {

    private static TaskList todoList = new TaskList();
    private static Scanner sc = new Scanner(System.in);

   
