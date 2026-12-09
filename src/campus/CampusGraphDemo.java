package campus;

import java.util.*;

public class CampusGraphDemo {

    public static void main(String[] args) {

        CampusGraph graph = new CampusGraph();

        // Create campus locations
        CampusLocation library =
            new CampusLocation("Library");

        CampusLocation canteen =
            new CampusLocation("Canteen");

        CampusLocation laboratory =
            new CampusLocation("Computer Laboratory");

        CampusLocation gym =
            new CampusLocation("Gymnasium");

        CampusLocation admin =
            new CampusLocation("Administration Building");

        // Connect campus buildings
        graph.addRoad(library, canteen, 100);
        graph.addRoad(canteen, laboratory, 150);
        graph.addRoad(laboratory, gym, 200);
        graph.addRoad(gym, admin, 120);
        graph.addRoad(library, admin, 300);

        // Display Campus Map
        System.out.println("===== CAMPUS MAP =====");
        graph.displayGraph();

        // BFS Shortest Route
        System.out.println("\n===== BFS SHORTEST ROUTE =====");

        List<CampusLocation> bfsRoute =
            BreadthFirstSearch.findShortestRoute(
                graph, library, gym
            );

        System.out.println("From Library to Gymnasium:");
        System.out.println(bfsRoute);

        // DFS Traversal
        System.out.println("\n===== DFS TRAVERSAL =====");

        List<CampusLocation> dfsRoute =
            DepthFirstSearch.findReachableLocations(
                graph, library
            );

        System.out.println("Locations reachable from Library:");
        System.out.println(dfsRoute);

        // Display Campus Locations
        System.out.println("\n===== CAMPUS LOCATIONS =====");

        for (CampusLocation location : graph.getLocations()) {
            System.out.println("- " + location);
        }
    }
}