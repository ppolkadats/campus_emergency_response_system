package campus;

import java.util.*;

public class DepthFirstSearch {

    public static List<CampusLocation> findReachableLocations(
            CampusGraph graph,
            CampusLocation start) {

        List<CampusLocation> result = new ArrayList<>();

        if (graph == null || start == null ||
            !graph.containsLocation(start)) {
            return result;
        }

        Set<CampusLocation> visited = new LinkedHashSet<>();

        // Sugdan ang DFS traversal
        dfs(graph, start, visited);

        result.addAll(visited);

        return result;
    }

    // Recursive nga DFS method
    private static void dfs(
            CampusGraph graph,
            CampusLocation current,
            Set<CampusLocation> visited) {

        // I mark nga na visit na ang current location
        visited.add(current);

        // check the all connections
        for (Edge edge : graph.getNeighbors(current)) {

            CampusLocation neighbor = edge.getDestination();

            // Kung wala pa na visit, padayon sa sunod nga location
            if (!visited.contains(neighbor)) {
                dfs(graph, neighbor, visited);
            }
        }
    }
}
