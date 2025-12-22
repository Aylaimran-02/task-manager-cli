import java.io.*;
// Show Task Feature Evaluation
// Evaluated by Alishba
// This feature allows users to view all added tasks clearly


public class TaskManager {

    static final String FILE_NAME = "tasks.txt";

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java TaskManager <add/show/delete> [task]");
            return;
        }

        String command = args[0];

        switch (command) {
            case "add":
                addTask(args);    // Ayla's feature
                break;
            case "show":
                System.out.println("Feature not implemented yet");
                break;
            case "delete":
                System.out.println("Feature not implemented yet");
                break;
            default:
                System.out.println("Invalid command");
        }
    }

    // -------- Ayla: add-task feature --------
    static void addTask(String[] args) {
        if (args.length < 2) {
            System.out.println("Please provide a task");
            return;
        }

        try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
            fw.write(args[1] + "\n");
            System.out.println("Task added successfully");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
