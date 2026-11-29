import java.util.*;

public class TaskManager {

    static String switchTask() {
        return "switch";
    }

    static Scanner sc = new Scanner(System.in);

    static Map<Integer, String> tasks = new HashMap<>();

    static void addTask() {

        int i = 0;

        while (true) {

            i++;

            System.out.println("Enter a task:");

            String newTask = sc.nextLine().strip();

            if (newTask.equalsIgnoreCase(switchTask())) {
                System.out.println("Type modename to switch to the mode & type 'exit' to quit.");
                return;
            }

            if (newTask.equalsIgnoreCase("exit")) {
                return;
            }

            if (newTask.isEmpty()) {
                System.out.println("can't take an empty task");
                continue;
            }

            tasks.put(i, newTask);

            for (Map.Entry<Integer, String> e : tasks.entrySet()) {

                System.out.println(e.getKey() + ". " + e.getValue());

            }
        }
    }

    static void deleteTask() {

        System.out.println("Which task do you want to delete? Please enter the number of the task: ");

        int delete = sc.nextInt();
        sc.nextLine();

        if (tasks.containsKey(delete)) {

            tasks.remove(delete);
            System.out.println("Task deleted.");

        } else {

            System.out.println("Task not found.");

        }

    }

    static void viewTask() {

        if (tasks.isEmpty()) {
            System.out.println("There is no task created yet.");
            return;
        }

        for (Map.Entry<Integer, String> e : tasks.entrySet()) {

            System.out.println(e.getKey() + ". " + e.getValue());

        }

    }
    public static void main(String[] args) {

        while (true) {

            System.out.println("Select a mode: AddTask // DeleteTask // ViewTask");

            String userInput = sc.nextLine().strip();

            switch (userInput) {

                case "AddTask":
                    addTask();
                    break;

                case "DeleteTask":
                    deleteTask();
                    break;

                case "ViewTask":
                    viewTask();
                    break;

                case "switch":
                    switchTask();
                    System.out.println("Type modename to switch to the mode & type 'exit' to quit.");

            }

            if (userInput.equalsIgnoreCase("exit")) {
                break;
            }

        }

    }
}