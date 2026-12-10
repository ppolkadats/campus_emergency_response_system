package campus;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

public class ConsoleMenu {

    private final Scanner scanner = new Scanner(System.in);

    // Lists for storing our records
    private final CustomStack actionHistory = new CustomStack();
    private final ArrayList<Incident> incidents = new ArrayList<>();
    private final ArrayList<Responder> responderList = new ArrayList<>();
    private final ArrayList<Resource> resourceList = new ArrayList<>();

    // Charles's manager uses the Queue, Heap, and BST
    private final IncidentManager incidentManager = new IncidentManager();

    // Remember which responder handled each incident
    private final Map<Integer, Responder> assignedResponders = new HashMap<>();

    // Athena's campus Graph and list of campus locations
    private final CampusGraph campusGraph = new CampusGraph();
    private final ArrayList<CampusLocation> campusLocations = new ArrayList<>();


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

        // Create Athena's campus map when the program starts
        setupCampusGraph();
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

            System.out.println("\n---- EMERGENCY MANAGEMENT ----");
            System.out.println("\n9. View Incoming Queue");
            System.out.println("10. Prioritize Incoming Incidents");
            System.out.println("11. Dispatch Responder");
            System.out.println("12. Resolve Incident");

            System.out.println("\n---- CAMPUS NAVIGATION ----");
            System.out.println("\n13. View Campus Map and Locations");
            System.out.println("14. BFS Route (Fewest Roads)");
            System.out.println("15. DFS Traversal");
            System.out.println("16. Recommend Emergency Route");
            System.out.println("\n0. Exit");
            System.out.print("\nEnter your choice: ");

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

                case "9":
                    viewIncomingIncidents();
                    break;

                case "10":
                    prioritizeIncidents();
                    break;

                case "11":
                    dispatchResponder();
                    break;

                case "12":
                    resolveIncident();
                    break;

                case "13":
                    viewCampusMap();
                    break;

                case "14":
                    findRouteBFS();
                    break;

                case "15":
                    traverseCampusDFS();
                    break;

                case "16":
                    recommendEmergencyRoute();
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

        try {
            // Send the incident to Charles's Queue and BST
            incidentManager.reportIncident(newIncident);

            // Keep the incident in our list for searching and sorting
            newIncident.addTimelineEvent("Incident Reported");
            incidents.add(newIncident);

            actionHistory.push("\nReported incident #" + id);

            System.out.println("Incident reported successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println("Cannot report incident: " + e.getMessage());
        }
    }

    // Displays all reported incidents
    public void viewIncidents() {

        System.out.println("\n===== INCIDENT LIST =====");

        if (incidents.isEmpty()) {
            System.out.println("No incidents reported yet.");
        } else {

            for (Incident incident : incidents) {

                System.out.println("\nID: " + incident.getId());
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



    // View incidents waiting in the FIFO Queue
    public void viewIncomingIncidents() {
        System.out.println("\n===== INCOMING INCIDENT QUEUE =====");

        Incident[] incoming = incidentManager.getIncomingQueue().toArray();

        if (incoming.length == 0) {
            System.out.println("No incoming incidents in the queue.");
            return;
        }

        for (Incident incident : incoming) {
            System.out.println("ID: " + incident.getId()
                    + " | Severity: " + incident.getSeverity()
                    + " | " + incident.getDescription());
        }
    }

    // Move incoming incidents into the Priority Heap
    public void prioritizeIncidents() {
        System.out.println("\n===== PRIORITIZE INCIDENTS =====");

        int moved = incidentManager.prioritizeAllIncoming();

        System.out.println("Moved " + moved + " incident(s) from Queue to Heap.");
        System.out.println("Waiting for dispatch: " + incidentManager.getWaitingCount());

        if (incidentManager.getWaitingCount() > 0) {
            Incident next = incidentManager.getPriorityHeap().peek();

            System.out.println("Most urgent: ID " + next.getId()
                    + " (Severity " + next.getSeverity() + ")");
        }

        if (moved > 0) {
            actionHistory.push("Prioritized " + moved + " incoming incident(s)");
        }
    }

    // Dispatch the most urgent incident to an available responder
    public void dispatchResponder() {
        System.out.println("\n===== DISPATCH RESPONDER =====");

        if (incidentManager.getWaitingCount() == 0) {
            System.out.println("No prioritized incidents. Choose Option 10 first.");
            return;
        }

        viewResponders();

        System.out.print("Enter available responder ID: ");
        int responderId = readNumber();

        if (responderId <= 0) {
            System.out.println("Invalid responder ID!");
            return;
        }

        Responder chosen = null;

        for (Responder responder : responderList) {
            if (responder.getId() == responderId) {
                chosen = responder;
                break;
            }
        }

        if (chosen == null) {
            System.out.println("Responder not found.");
            return;
        }

        try {
            Incident dispatched = incidentManager.dispatchNextIncident(chosen);

            assignedResponders.put(dispatched.getId(), chosen);

            chosen.setLocation(dispatched.getLocation());

            dispatched.addTimelineEvent("Dispatched to " + chosen.getName());

            actionHistory.push("Dispatched incident #" + dispatched.getId()
                    + " to " + chosen.getName());

            System.out.println("Incident #" + dispatched.getId()
                    + " dispatched to " + chosen.getName() + "!");

        } catch (IllegalArgumentException | IllegalStateException
                | java.util.NoSuchElementException e) {

            System.out.println("Dispatch failed: " + e.getMessage());
        }
    }

    // Resolve an incident and free its assigned responder
    public void resolveIncident() {
        System.out.println("\n===== RESOLVE INCIDENT =====");

        System.out.print("Enter incident ID to resolve: ");
        int id = readNumber();

        if (id <= 0) {
            System.out.println("Invalid incident ID!");
            return;
        }

        Responder assigned = assignedResponders.get(id);

        if (assigned == null) {
            System.out.println("No dispatched responder was recorded for this incident.");
            return;
        }

        try {
            Incident resolved = incidentManager.resolveIncident(id, assigned);

            resolved.addTimelineEvent("Incident Resolved");

            actionHistory.push("Resolved incident #" + id);

            assignedResponders.remove(id);

            System.out.println("Incident #" + id + " resolved successfully!");

        } catch (IllegalStateException | java.util.NoSuchElementException e) {
            System.out.println("Cannot resolve incident: " + e.getMessage());
        }
    }


    // Create campus locations and connect them using Athena's Graph
    private void setupCampusGraph() {
        CampusLocation library = new CampusLocation("Library");
        CampusLocation canteen = new CampusLocation("Canteen");
        CampusLocation computerLab = new CampusLocation("Computer Laboratory");
        CampusLocation gymnasium = new CampusLocation("Gymnasium");
        CampusLocation admin = new CampusLocation("Administration Building");

        campusLocations.add(library);
        campusLocations.add(canteen);
        campusLocations.add(computerLab);
        campusLocations.add(gymnasium);
        campusLocations.add(admin);

        // Use the same roads and distances from CampusGraphDemo.java
        campusGraph.addRoad(library, canteen, 100);
        campusGraph.addRoad(library, admin, 300);
        campusGraph.addRoad(canteen, computerLab, 150);
        campusGraph.addRoad(computerLab, gymnasium, 200);
        campusGraph.addRoad(gymnasium, admin, 120);
    }

    // View the campus roads and available locations
    public void viewCampusMap() {
        System.out.println("\n===== CAMPUS MAP =====");
        campusGraph.displayGraph();

        System.out.println("\n===== CAMPUS LOCATIONS =====");
        showCampusLocations();
    }

    // Print numbered locations so the user can choose one
    private void showCampusLocations() {
        for (int i = 0; i < campusLocations.size(); i++) {
            System.out.println((i + 1) + ". " + campusLocations.get(i));
        }
    }

    // Read a location number and return the selected location
    private CampusLocation chooseCampusLocation(String message) {
        System.out.println("\nAvailable campus locations:");
        showCampusLocations();
        System.out.print(message);
        int choice = readNumber();

        if (choice < 1 || choice > campusLocations.size()) {
            System.out.println("Invalid campus location. Please choose 1 to "
                    + campusLocations.size() + ".");
            return null;
        }

        return campusLocations.get(choice - 1);
    }

    // Find a route with the fewest road connections using BFS
    public void findRouteBFS() {
        System.out.println("\n===== BFS ROUTE =====");

        CampusLocation start = chooseCampusLocation("Enter starting location number: ");
        if (start == null) {
            return;
        }

        CampusLocation goal = chooseCampusLocation("\nEnter destination number: ");
        if (goal == null) {
            return;
        }

        List<CampusLocation> route = BreadthFirstSearch.findShortestRoute(
                campusGraph, start, goal);

        if (route == null || route.isEmpty()) {
            System.out.println("No route found.");
        } else {
            System.out.println("BFS Route: " + route);
            System.out.println("Number of roads: " + (route.size() - 1));
        }
    }

    // Use DFS to visit reachable campus locations
    public void traverseCampusDFS() {
        System.out.println("\n===== DFS TRAVERSAL =====");

        CampusLocation start = chooseCampusLocation("Enter starting location number: ");
        if (start == null) {
            return;
        }

        List<CampusLocation> visited = DepthFirstSearch.findReachableLocations(
                campusGraph, start);

        System.out.println("Locations reachable from " + start + ":");
        if (visited == null || visited.isEmpty()) {
            System.out.println("No reachable locations found.");
        } else {
            System.out.println(visited);
        }
    }

    // Recommend a route by total road distance using PriorityQueue
    public void recommendEmergencyRoute() {
        System.out.println("\n===== RECOMMEND EMERGENCY ROUTE =====");

        CampusLocation start = chooseCampusLocation("Enter starting location number: ");
        if (start == null) {
            return;
        }

        CampusLocation goal = chooseCampusLocation("Enter destination number: ");
        if (goal == null) {
            return;
        }

        // A zero heuristic makes Athena's algorithm use total road distance
        Map<CampusLocation, Integer> heuristic = new HashMap<>();

        RouteRecommender.recommendRoute(campusGraph, start, goal, heuristic);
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
