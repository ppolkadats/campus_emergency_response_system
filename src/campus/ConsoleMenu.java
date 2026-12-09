package campus;

import java.util.Scanner;
import java.util.ArrayList;

public class ConsoleMenu {

    private final Scanner scanner = new Scanner(System.in);

    // Lists for storing our records
        private final CustomStack actionHistory = new CustomStack();
    private final ArrayList<Incident> incidents = new ArrayList<>();
    private final ArrayList<Responder> responderList = new ArrayList<>();
    private final ArrayList<Resource> resourceList = new ArrayList<>();
   

    // Constructor - adds sample data
    public ConsoleMenu() {

        responderList.add(new Responder(
            101, "Juan Dela Cruz", "MEDICAL", "Clinic"
        ));

        responderList.add(new Responder(
            102, "Maria Santos", "FIRE", "Security Office"
        ));

        responderList.add(new Responder(
            103, "Pedro Reyes", "SECURITY", "Main Gate"
        ));

        resourceList.add(new Resource(
            201, "First Aid Kit", 10
        ));

        resourceList.add(new Resource(
            202, "Fire Extinguisher", 5
        ));

        resourceList.add(new Resource(
            203, "Emergency Radio", 8
        ));
    }

    // Displays the main menu
    public void start() {

        boolean running = true;

        while (running) {

            System.out.println("\n========================================");
            System.out.println("|   CAMPUS EMERGENCY RESPONSE SYSTEM   |");
            System.out.println("========================================");
            System.out.println("1. Report Incident");
            System.out.println("2. View Incidents");
            System.out.println("3. View Responders");
            System.out.println("4. View Resources");
            System.out.println("5. View Action History");
            System.out.println("6. Search Incident by ID");
            System.out.println("7. Sort Incidents (Bubble Sort)");
            System.out.println("8. Sort Incidents (Selection Sort)");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":
                    reportIncident();
                    break;

                case "2":
                    viewIncidents();
                    break;

                case "3":
                    viewResponders();
                    break;

                case "4":
                    viewResources();
                    break;

                case "5":
                    System.out.println("\n=====ACTION HISTORY=====");
                   actionHistory.displayHistory();
                    break;

                case "6":
                    SearchIncident();
                    break;
                case "7":
                        sortIncidentsBubble();
                        break;

                case "8":
                     sortIncidentsSelection();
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

    // Allows the user to report an incident
    public void reportIncident() {

        System.out.println("\n===== REPORT INCIDENT =====");

        System.out.print("Enter incident ID: ");
        int id = readNumber();

            // check if the ID is a positive number or valid
         if (id <= 0) {
                System.out.println("Incident ID must be a positive number!");
                return;
            }

        // Check if the ID already exists
      for (Incident incident : incidents) {
            if (incident.getId() == id) {
                System.out.println("Incident ID already exists!");
                return;
            }

        }

        System.out.print("Enter description: ");
        String description = scanner.nextLine().trim();

        if (description.isEmpty()) {
            System.out.println("Description cannot be empty.");
            return;
        }

        System.out.println("Severity Levels:");
        System.out.println("1 - Critical");
        System.out.println("2 - High");
        System.out.println("3 - Medium");
        System.out.println("4 - Low");

        System.out.print("Enter severity: ");
        int severity = readNumber();

        if (severity < 1 || severity > 4) {
            System.out.println("Invalid severity level!");
            return;
        }

        System.out.print("Enter location: ");
        String location = scanner.nextLine().trim();

        if (location.isEmpty()) {
            System.out.println("Location cannot be empty.");
            return;
        }

        Incident newIncident = new Incident(
            id, description, severity, location);

        newIncident.addTimelineEvent("Incident Reported");

        incidents.add(newIncident);

        actionHistory.push("Reported incident #" + id);

        System.out.println("Incident reported successfully!");
    }

    // Displays all reported incidents
    public void viewIncidents() {

        System.out.println("\n===== INCIDENT LIST =====");

        if (incidents.isEmpty()) {
            System.out.println("No incidents reported yet.");
        } else {

            for (Incident incident : incidents) {

                System.out.println("ID: " + incident.getId());
                System.out.println("Description: "
                        + incident.getDescription());
                System.out.println("Severity: "
                        + incident.getSeverity());
                System.out.println("Location: "
                        + incident.getLocation());
                System.out.println("Status: "
                        + incident.getStatus());

                     incident.displayTimeline();   
                System.out.println("-------------------------");
            }
        }
    }

    // Displays all available responder records
    public void viewResponders() {

        System.out.println("\n===== RESPONDER LIST =====");

        if (responderList.isEmpty()) {
            System.out.println("No responders found.");
        } else {

            for (Responder responder : responderList) {

                System.out.println("ID: " + responder.getId());
                System.out.println("Name: " + responder.getName());
                System.out.println("Specialization: "
                        + responder.getSpecialization());
                System.out.println("Location: "
                        + responder.getLocation());
                System.out.println("Available: "
                        + responder.isAvailable());
                System.out.println("-------------------------");
            }
        }
    }

    // Displays all available equipment
    public void viewResources() {

        System.out.println("\n===== RESOURCE LIST =====");

        if (resourceList.isEmpty()) {
            System.out.println("No resources found.");
        } else {

            for (Resource resource : resourceList) {

                System.out.println("ID: " + resource.getId());
                System.out.println("Name: " + resource.getName());
                System.out.println("Total Quantity: "
                        + resource.getTotalQuantity());
                System.out.println("Available Quantity: "
                        + resource.getAvailableQuantity());
                System.out.println("-------------------------");
            }
        }
    }

    // Reads a whole number without crashing on letters
    public int readNumber() {

        String input = scanner.nextLine().trim();

        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number!");
            return -1;
        }
    }

    public void SearchIncident() {
        System.out.println("\n===== SEARCH INCIDENT =====");
        
        System.out.print("Enter incident ID to search: ");
        int id = readNumber();

        if (id <= 0) {
            System.out.println("Incident ID must be a positive number!");
            return;
        }

        Incident result = SequentialSearch.searchById(incidents, id);

        if (result != null) {
            System.out.println("Incident found:");
            System.out.println("\nID: " + result.getId());
            System.out.println("Description: " + result.getDescription());
            System.out.println("Severity: " + result.getSeverity());
            System.out.println("Location: " + result.getLocation());
            System.out.println("Status: " + result.getStatus());
           
            result.displayTimeline();
        } else {
            System.out.println("No incident found with ID: " + id);
        }
    }


        public void sortIncidentsBubble() {
            System.out.println("\n===== BUBBLE SORT INCIDENTS =====");

            if (incidents.isEmpty()) {
                System.out.println("No incidents to sort.");
                return;
            }

            // Bubble sort by severity
            BubbleSort.sortBySeverity(incidents);

            System.out.println("Incidents sorted by severity successfully!");

            for (Incident incident : incidents) {
                System.out.println("\nID: " + incident.getId());
                System.out.println("Description: " + incident.getDescription());
                System.out.println("Severity: " + incident.getSeverity());
                System.out.println("Location: " + incident.getLocation());
                System.out.println("Status: " + incident.getStatus()); 


            }
        }
            // Sort incidents using selection sort
        public void sortIncidentsSelection() {
            System.out.println("\n===== SELECTION SORT INCIDENTS =====");

            if (incidents.isEmpty()) {
                System.out.println("No incidents to sort.");
                return;
            }

            // Selection sort by severity
            SelectionSort.sortBySeverity(incidents);

            System.out.println("Incidents sorted by severity successfully!");

            for (Incident incident : incidents) {
                System.out.println("\nID: " + incident.getId());
                System.out.println("Description: " + incident.getDescription());
                System.out.println("Severity: " + incident.getSeverity());
                System.out.println("Location: " + incident.getLocation());
                System.out.println("Status: " + incident.getStatus()); 
         
            }
        }



    /*  // Sort incidents by ID using Selection Sort
    public static void sortById(ArrayList<Incident> incidents) {

        int n = incidents.size();

        for (int i = 0; i < n - 1; i++) {

            int minIndex = i;

            for (int j = i + 1; j < n; j++) {

                if (incidents.get(j).getId() <
                    incidents.get(minIndex).getId()) {

                    minIndex = j;
                }
            }

            Incident temp = incidents.get(i);
            incidents.set(i, incidents.get(minIndex));
            incidents.set(minIndex, temp);
        }
    }*/


}
