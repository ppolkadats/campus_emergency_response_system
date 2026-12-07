package campus;

import java.util.Scanner;

public class ConsoleMenu {

    private final Scanner scanner = new Scanner(System.in);

    public void start() {
        boolean running = true;

        while (running) {
            System.out.println("\n========================================");
            System.out.println(" CAMPUS EMERGENCY RESPONSE SYSTEM");
            System.out.println("========================================");
            System.out.println("1. Report Incident");
            System.out.println("2. View Incidents");
            System.out.println("3. View Responders");
            System.out.println("4. View Resources");
            System.out.println("5. View Action History");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.println("Incident reporting coming soon!");
                    break;
                case "2":
                    System.out.println("Incident list coming soon!");
                    break;
                case "3":
                    System.out.println("Responder list coming soon!");
                    break;
                case "4":
                    System.out.println("Resource list coming soon!");
                    break;
                case "5":
                    System.out.println("Action history coming soon!");
                    break;
                case "0":
                    System.out.println("Thank you for using the system!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}