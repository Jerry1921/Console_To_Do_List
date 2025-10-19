import java.util.Scanner;
import java.util.stream.Stream;

public class ConsoleToDoList {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        TaskManager manager = new TaskManager();

        System.out.println("=== 📝 Welcome to Console To-Do List ===");
        System.out.println("Commands: ");
        System.out.println("  a           → Add a new task");
        System.out.println("  v<id>       → View a task by ID (e.g., v101)");
        System.out.println("  v<date>     → View tasks by date (e.g., v14/09/2025)");
        System.out.println("  d<id>       → Delete a task by ID (e.g., d102)");
        System.out.println("========================================");

        while (true){
            System.out.println("\nEnter command: ");
            String command = sc.nextLine().trim();

            if (command.equalsIgnoreCase("a")){
                System.out.println("Message: ");
                String message = sc.nextLine();
                System.out.println("Date (dd/MM/yyyy)");
                String date = sc.nextLine();
                manager.addTask(message, date);
            } else if (command.startsWith("v")) {
                String arg = command.substring(1);
                if (arg.matches("\\d+")){
                    manager.viewById(Long.parseLong(arg));
                }else {
                    manager.viewByDate(arg);
                }
            } else if (command.startsWith("d")) {
                String arg = command.substring(1);
                if (arg.matches("\\d+")){
                    manager.deleteTask(Long.parseLong(arg));
                }else {
                    System.out.println("Invalid delete command!");
                }
            }
            else {
                System.out.println("Unknown command. Try again.");
            }
        }
    }
}
