package campus;

import java.util.*;

public class CampusGraphDemo {

    public static void main(String[] args) {

        // CREATE CAMPUS LOCATIONS
        CampusLocation library =
            new CampusLocation("Library");

        CampusLocation canteen =
            new CampusLocation("Canteen");

        CampusLocation computerLab =
            new CampusLocation("Computer Laboratory");

        CampusLocation gymnasium =
            new CampusLocation("Gymnasium");

        CampusLocation admin =
            new CampusLocation("Administration Building");

        // CREATE CAMPUS GRAPH
        CampusGraph graph = new CampusGraph();

        // ADD CAMPUS ROADS
        graph.addRoad(library, canteen, 100);
        graph.addRoad(library, admin, 300);
        graph.addRoad(canteen, computerLab, 150);
        graph.addRoad(computerLab, gymnasium, 200);
        graph.addRoad(gymnasium, admin, 120);

        // DISPLAY CAMPUS MAP
        System.out.println("===== CAMPUS MAP =====");
        graph.displayGraph();

        // BFS TEST
        System.out.println("\n===== BFS SHORTEST ROUTE =====");

        List<CampusLocation> bfsRoute =
            BreadthFirstSearch.findShortestRoute(
                graph, library, gymnasium
            );

        System.out.println("From Library to Gymnasium:");
        System.out.println(bfsRoute);

        // DFS TEST
        System.out.println("\n===== DFS TRAVERSAL =====");

        List<CampusLocation> dfsRoute =
            DepthFirstSearch.findReachableLocations(
                graph, library
            );

        System.out.println("Locations reachable from Library:");
        System.out.println(dfsRoute);

        // DISPLAY CAMPUS LOCATIONS
        System.out.println("\n===== CAMPUS LOCATIONS =====");

        for (CampusLocation location : graph.getLocations()) {
            System.out.println("- " + location);
        }

        // ROUTE RECOMMENDER TEST
        System.out.println("\n===== ROUTE RECOMMENDER =====");

        Map<CampusLocation, Integer> heuristic =
            new HashMap<>();

        RouteRecommender.recommendRoute(
            graph,
            library,
            gymnasium,
            heuristic
        );
    }
}
