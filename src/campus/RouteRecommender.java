package campus;

import java.util.*;

public class RouteRecommender {

    private static class Node {
        CampusLocation location;
        int cost;
        int priority;

        Node(CampusLocation location, int cost, int priority) {
            this.location = location;
            this.cost = cost;
            this.priority = priority;
        }
    }

    public static void recommendRoute(
        CampusGraph graph,
        CampusLocation start,
        CampusLocation goal,
        Map<CampusLocation, Integer> heuristic
    ) {

        if (graph == null || start == null || goal == null) {
            throw new IllegalArgumentException("Invalid input.");
        }

        if (!graph.containsLocation(start) ||
            !graph.containsLocation(goal)) {
            System.out.println("Location not found.");
            return;
        }

        PriorityQueue<Node> queue = new PriorityQueue<>(
            Comparator.comparingInt((Node n) -> n.priority)
                      .thenComparingInt(n -> n.cost)
        );

        Map<CampusLocation, Integer> costSoFar = new HashMap<>();
        Map<CampusLocation, CampusLocation> previous = new HashMap<>();

        costSoFar.put(start, 0);

        int startH = heuristic.getOrDefault(start, 0);

        queue.add(new Node(start, 0, startH));

        while (!queue.isEmpty()) {

            Node current = queue.poll();

            if (current.cost != costSoFar.getOrDefault(
                current.location, Integer.MAX_VALUE)) {
                continue;
            }

            if (current.location.equals(goal)) {

                List<CampusLocation> path = new ArrayList<>();

                CampusLocation step = goal;

                while (step != null) {
                    path.add(step);
                    step = previous.get(step);
                }

                Collections.reverse(path);

                System.out.println("===== RECOMMENDED ROUTE =====");
                System.out.println("Route: " + path);
                System.out.println("Total Distance: " + current.cost);

                return;
            }

            for (Edge edge : graph.getNeighbors(current.location)) {

                CampusLocation next = edge.getDestination();

                int newCost = current.cost + edge.getDistance();

                if (newCost < costSoFar.getOrDefault(
                    next, Integer.MAX_VALUE)) {

                    costSoFar.put(next, newCost);
                    previous.put(next, current.location);

                    int h = heuristic.getOrDefault(next, 0);

                    queue.add(new Node(
                        next,
                        newCost,
                        newCost + h
                    ));
                }
            }
        }

        System.out.println("No route found.");
    }
}