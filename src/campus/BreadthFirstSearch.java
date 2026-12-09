package campus;

import java.util.*;

public class BreadthFirstSearch {

    public static List<CampusLocation> findShortestRoute(
            CampusGraph graph,
            CampusLocation start,
            CampusLocation destination) {

        if (graph == null || start == null || destination == null) {
            return Collections.emptyList();
        }

        if (!graph.containsLocation(start) ||
            !graph.containsLocation(destination)) {
            return Collections.emptyList();
        }

        if (start.equals(destination)) {
            return new ArrayList<>(Arrays.asList(start));
        }

        Queue<CampusLocation> queue = new LinkedList<>();
        Set<CampusLocation> visited = new HashSet<>();

        Map<CampusLocation, CampusLocation> previous = new HashMap<>();

        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {

            CampusLocation current = queue.poll();

            for (Edge edge : graph.getNeighbors(current)) {

                CampusLocation neighbor = edge.getDestination();

                if (!visited.contains(neighbor)) {

                    visited.add(neighbor);
                    previous.put(neighbor, current);
                    queue.add(neighbor);

                    if (neighbor.equals(destination)) {
                        return buildPath(previous, start, destination);
                    }
                }
            }
        }

        return Collections.emptyList();
    }

    private static List<CampusLocation> buildPath(
            Map<CampusLocation, CampusLocation> previous,
            CampusLocation start,
            CampusLocation destination) {

        List<CampusLocation> path = new ArrayList<>();

        CampusLocation current = destination;

        while (current != null) {
            path.add(current);
            current = previous.get(current);
        }

        Collections.reverse(path);

        if (!path.get(0).equals(start)) {
            return Collections.emptyList();
        }

        return path;
    }
}
