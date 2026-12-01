-- Project: To Do List--

This is a terminal to-do list written in Java. You can add tasks, set a due date for a task, view all tasks, mark a task as complete, edit a task, and delete a task. The program has three classes: Task stores one task, TaskList manages the list, and ToDoList runs the menu. It uses core OOP ideas such as encapsulation, constructors, getters and setters, composition, and an ArrayList with generics. Input is checked, and invalid numbers are handled without crashing.

Java Topics Used in the Project

.Class In this project: Task, TaskList and ToDoList are three separate classes. Task describes one task, TaskList manages many tasks, and ToDoList runs the menu. Why: Each class has one job, so the program is easier to read and change.

.Object In this project: When you add a task, the program creates a new Task object for it, and the program creates one TaskList object to hold all tasks. Why: Each task needs its own description, status and due date, so each task is its own object.

. Fields (Attributes) In this project: Task stores its description, completed status and due date in fields. TaskList stores its tasks in one list field. Why: Fields keep the data that belongs to each task.

. Encapsulation In this project: The fields in Task are private, so ToDoList cannot change them directly. When you edit or set a due date, ToDoList must use the methods of the Task. Why: The task changes only through its methods, so its data stays under control.

. Access Modifiers In this project: The fields are private, so only the Task class can use them. The getter and setter methods are public, so ToDoList can use them. Task and TaskList have no modifier, so they can be used inside the same file. Why: Private parts stay hidden, and public parts are the ones the menu needs.

. Constructor In this project: The Task constructor runs when a task is added. It saves the task text, sets the status to not completed, and sets the due date to "No due date". Why: Every new task starts in the correct state, so no task is created half-filled.

. The this Keyword In this project: In the constructor and the setters, this refers to the task's own field, and the plain name refers to the value that was passed in. Why: The field and the value can have the same name, and this makes it clear which one is meant.

. Getters and Setters In this project: Getters read the description, due date and completed status. Setters change the description and due date. The menu uses them when you edit a task or set a due date. Why: The menu can read and change a task's data without touching the private fields directly.

. Methods that Change State In this project: When you choose option 4, the program calls the method that marks the task as completed. Why: One method makes one change, which is easier to test and understand.

. Method Overriding (toString) In this project: The Task class has its own version of toString, so when you view all tasks, each line shows the number, the description, the completed label, and the due date. Why: Java uses this method when it prints a task, so the output is readable text.

. Composition In this project: TaskList contains a list of Task objects. Why: The list of tasks is kept inside TaskList, so the menu does not need to manage the list itself.

. Generics In this project: The task list is set to hold only Task objects. Why: It stops other types of objects from being added by mistake.

. ArrayList Methods In this project: The program adds tasks, checks whether the list is empty, counts tasks, reads one task by its position, and removes one task. Why: The list can grow and shrink while the program runs, without a fixed size.

. Validation In this project: Before the program uses a task number, it checks that the number is between 1 and the number of tasks. Why: A number outside the list would cause an error, so the program checks it first.

. Exception Handling In this project: When the program converts the user's typed text to a number, it catches the error if the user types letters. Why: The program shows a message and asks again instead of crashing.

. Static Members In this project: The shared task list and the shared input reader are static, and so are the menu methods such as main, addTask and viewTasks. Why: The main method can run the menu without creating a ToDoList object, and all menu methods share the same list.

. The main Method In this project: The main method shows the menu in a loop and runs the right action for each choice. Why: Java starts the program at the main method.

. Loops In this project: A loop that never stops keeps the menu running. Another loop goes through the list and prints each task with its number. Why: The menu must keep running until you choose Exit, and the list must print every task.

. Switch Statement In this project: The switch statement picks the right action for menu options 1 to 7. Why: One value with many options is easier to read in a switch than in many separate checks.

. Ternary Operator In this project: The status text shows the completed label only when the task is done, and is empty otherwise. Why: It is a short way to write a simple if-else choice in one line.

. Helper Method In this project: One method shows a message and reads a task number. Mark complete, edit, set due date and delete all use it. Why: The same code is written once instead of four times.

. Scanner (Reading Input) In this project: The scanner reads what the user types, such as menu choices, task text, and dates. Why: The program needs the user's input to work.

. String Methods In this project: The program removes extra spaces from the menu input, and joins text pieces to build the output line. Why: Removing spaces stops a space from making a valid number look invalid.

. Boolean Values In this project: The completed status is true or false, and the checks for empty list and valid number give true or false. Why: A yes-or-no answer is the right type for a status or a check.

. Multiple Classes in One File In this project: ToDoList is public, so its name matches the file name. Task and TaskList are not public. Why: Only one public class is allowed in a file, and it must match the file name. The other classes can stay in the same file.
