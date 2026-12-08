package campus;

import java.util.*;

public class CampusGraph {

    private Map<CampusLocation, List<Edge>> adjacencyList;

    public CampusGraph() {
        adjacencyList = new LinkedHashMap<>();
    }

    // Magdugang og bag-ong campus location
    public void addLocation(CampusLocation location) {
        if (location == null) {
            throw new IllegalArgumentException(
                "Location cannot be null."
            );
        }

        adjacencyList.putIfAbsent(location, new ArrayList<>());
    }

    // Connect two locations by road.
    public void addRoad(
        CampusLocation from,
        CampusLocation to,
        int distance
    ) {
        if (from == null || to == null) {
            throw new IllegalArgumentException(
                "Locations cannot be null."
            );
        }

        if (distance < 0) {
            throw new IllegalArgumentException(
                "Distance cannot be negative."
            );
        }

        addLocation(from);
        addLocation(to);

        adjacencyList.get(from).add(new Edge(to, distance));

        adjacencyList.get(to).add(new Edge(from, distance));
    }

    public List<Edge> getNeighbors(CampusLocation location) {
        if (!adjacencyList.containsKey(location)) {
            return Collections.emptyList();
        }

        return Collections.unmodifiableList(
            adjacencyList.get(location)
        );
    }

    // Kuhaon ang tanang campus locations
    public Set<CampusLocation> getLocations() {
        return Collections.unmodifiableSet(
            adjacencyList.keySet()
        );
    }

    public boolean containsLocation(CampusLocation location) {
        return adjacencyList.containsKey(location);
    }

    public void displayGraph() {
        for (CampusLocation location : adjacencyList.keySet()) {

            System.out.print(location + " -> ");

            List<Edge> edges = adjacencyList.get(location);

            for (Edge edge : edges) {
                System.out.print(edge + " ");
            }

            System.out.println();
        }
    }
}
