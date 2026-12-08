package campus;

import java.util.*;

public class GreedyRouteFinder {

    private static class Node {
        CampusLocation location;
        int heuristic;

        Node(CampusLocation location, int heuristic) {
            this.location = location;
            this.heuristic = heuristic;
        }
    }

    public static List<CampusLocation> findRoute(
            CampusGraph graph,
            CampusLocation start,
            CampusLocation destination,
            Map<CampusLocation, Integer> heuristicValues) {

        if (graph == null || start == null ||
            destination == null || heuristicValues == null) {
            return Collections.emptyList();
        }

        if (!graph.containsLocation(start) ||
            !graph.containsLocation(destination)) {
            return Collections.emptyList();
        }

        if (start.equals(destination)) {
            return new ArrayList<>(Arrays.asList(start));
        }

        // PriorityQueue nga mag una sa location nga pinakagamay og heuristic
        PriorityQueue<Node> priorityQueue =
            new PriorityQueue<>(
                Comparator.comparingInt(node -> node.heuristic)
            );

        Set<CampusLocation> visited = new HashSet<>();

        // I record ang previous location para mabuo ang route
        Map<CampusLocation, CampusLocation> previous = new HashMap<>();

        priorityQueue.add(
            new Node(start, heuristicValues.getOrDefault(start, Integer.MAX_VALUE))
        );

        while (!priorityQueue.isEmpty()) {

            Node node = priorityQueue.poll();
            CampusLocation current = node.location;

            if (!visited.add(current)) {
                continue;
            }

            if (current.equals(destination)) {
                return buildPath(previous, start, destination);
            }

            for (Edge edge : graph.getNeighbors(current)) {

                CampusLocation neighbor = edge.getDestination();

                if (!visited.contains(neighbor)) {

                    previous.putIfAbsent(neighbor, current);

                    int heuristic = heuristicValues.getOrDefault(
                        neighbor, Integer.MAX_VALUE
                    );

                    priorityQueue.add(new Node(neighbor, heuristic));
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

        if (path.isEmpty() || !path.get(0).equals(start)) {
            return Collections.emptyList();
        }

        return path;
    }
}
