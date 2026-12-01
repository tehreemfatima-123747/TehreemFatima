import java.util.ArrayList;
import java.util.Scanner;
// project partners ==> Noor ul huda Brohi ,, Tehreem Fatima Bughio.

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
public class ToDoList {

    private static TaskList todoList = new TaskList();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            displayMenu();
            int choice = readInt();
            switch (choice) {
                case 1:
                    addTask();
                    break;
                case 2:
                    setDueDate();
                    break;
                case 3:
                    viewTasks();
                    break;
                case 4:
                    markTaskAsComplete();
                    break;
                case 5:
                    editTask();
                    break;
                case 6:
                    deleteTask();
                    break;
                case 7:
                    System.out.println("Exiting...goodbye! ");
                    return;
                default:
                    System.out.println("Invalid choice, please try again.");
                    break;
            }
        }
    }
    public static void displayMenu() {
        System.out.println("---to do list Menu---");
        System.out.println(" Enter -> 1 to Add a Task ");
        System.out.println(" Enter -> 2 to Set a Due Date ");
        System.out.println(" Enter -> 3 to View all Tasks ");
        System.out.println(" Enter -> 4 to Mark a Task as Complete ");
        System.out.println(" Enter -> 5 to Edit a Task ");
        System.out.println(" Enter -> 6 to Delete a Task ");
        System.out.println(" Enter -> 7 to Exit ");
        System.out.println("Enter your choice : ");
    }
    public static int readInt() {
        while (true) {
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number : ");
            }
        }
    }
    public static void addTask() {
        System.out.println("Enter the task : ");
        String newTask = sc.nextLine();
        todoList.addTask(newTask);
        System.out.println(" Task added successfully ");
    }
    public static void viewTasks() {
        if (todoList.isEmpty()) {
            System.out.println(" no task available ");
            return;
        }
        System.out.println(" ---Your tasks---");
        for (int i = 1; i <= todoList.size(); i++) {
            System.out.println(i + " , " + todoList.getTask(i));
        }
    }
    public static int askForTaskNumber(String message) {
        System.out.println(message);
        return readInt();
    }
    public static void markTaskAsComplete() {
        if (todoList.isEmpty()) {
            System.out.println(" no task available ");
            return;
        }
        viewTasks();
        int taskNumber = askForTaskNumber("Enter the task number to mark as complete ");
        if (!todoList.isValidNumber(taskNumber)) {
            System.out.println(" invalid task number ");
        } else {
            todoList.getTask(taskNumber).markCompleted();
            System.out.println(" Task marked as complete ! ");
        }
    }
    public static void editTask() {
        if (todoList.isEmpty()) {
            System.out.println(" no task available ");
            return;
        }
        viewTasks();
        int taskNumber = askForTaskNumber("Enter the task number to edit ");

        if (!todoList.isValidNumber(taskNumber)) {
            System.out.println(" invalid task number ");
        } else {
            System.out.println("Enter the new task text : ");
            String newText = sc.nextLine();
            todoList.getTask(taskNumber).setDescription(newText);
            System.out.println(" Task edited successfully ");
        }
    }
    public static void setDueDate() {
        if (todoList.isEmpty()) {
            System.out.println(" no task available ");
            return;
        }
        viewTasks();
        int taskNumber = askForTaskNumber("Enter the task number to set a due date ");

        if (!todoList.isValidNumber(taskNumber)) {
            System.out.println(" invalid task number ");
        } else {
            System.out.println("Enter the due date (for example 20-11-2026) : ");
            String date = sc.nextLine();
            todoList.getTask(taskNumber).setDueDate(date);
            System.out.println(" Due date set successfully ");
        }
    }
    public static void deleteTask() {
        if (todoList.isEmpty()) {
            System.out.println(" no task available ");
            return;
        }
        viewTasks();
        int taskNumber = askForTaskNumber("Enter the task number to delete ");

        if (!todoList.isValidNumber(taskNumber)) {
            System.out.println(" invalid task number ");
        } else {
            todoList.removeTask(taskNumber);
            System.out.println(" Task deleted successfully ");
        }
    }
}
