import java.util.*;
class Task {
	int id;
	String name;
	boolean completed;

	Task(int id, String name) {
		this.id = id;
		this.name = name;
		this.completed = false;
	}

	void display() {
		System.out.println(id + ". " + name +" [" + (completed ? "Completed" : "Pending") + "]");
	}
}

public class TodoApp {

	static ArrayList<Task> tasks = new ArrayList<>();
	static Scanner sc = new Scanner(System.in);
	static int id = 1;

	static void addTask() {
		System.out.print("Enter task name: ");
		String name = sc.nextLine();

		tasks.add(new Task(id++, name));
		System.out.println("Task added successfully!");
	}

	static void viewTasks() {
		if (tasks.isEmpty()) {
			System.out.println("No tasks available.");
			return;
		}

		for (Task task : tasks) {
			task.display();
		}
	}

	static void updateTask() {
		System.out.print("Enter task ID: ");
		int taskId = Integer.parseInt(sc.nextLine());

		for (Task task : tasks) {
			if (task.id == taskId) {
				System.out.print("Enter new task name: ");
				task.name = sc.nextLine();
				System.out.println("Task updated!");
				return;
			}
		}

		System.out.println("Task not found.");
	}

	static void deleteTask() {
		System.out.print("Enter task ID: ");
		int taskId = Integer.parseInt(sc.nextLine());

		for (Task task : tasks) {
			if (task.id == taskId) {
				tasks.remove(task);
				System.out.println("Task deleted!");
				return;
			}
		}

		System.out.println("Task not found.");
	}

	static void completeTask() {
		System.out.print("Enter task ID: ");
		int taskId = Integer.parseInt(sc.nextLine());

		for (Task task : tasks) {
			if (task.id == taskId) {
				task.completed = true;
				System.out.println("Task completed!");
				return;
			}
		}

		System.out.println("Task not found.");
	}

	public static void main(String[] args) {

		while (true) {
			System.out.println("\n===== TO DO APPLICATION =====");
			System.out.println("1. Add Task");
			System.out.println("2. View Tasks");
			System.out.println("3. Update Task");
			System.out.println("4. Delete Task");
			System.out.println("5. Complete Task");
			System.out.println("6. Exit");

			System.out.print("Enter your choice: ");
			int choice = Integer.parseInt(sc.nextLine());

			switch (choice) {
			case 1:
				addTask();
				break;

			case 2:
				viewTasks();
				break;

			case 3:
				updateTask();
				break;

			case 4:
				deleteTask();
				break;

			case 5:
				completeTask();
				break;

			case 6:
				System.out.println("Thank you!");
				return;

			default:
				System.out.println("Invalid choice!");
			}
		}
	}

}
