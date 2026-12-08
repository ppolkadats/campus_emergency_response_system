package campus;

public class Edge {

    private CampusLocation destination;

    private int distance;

    public Edge(CampusLocation destination, int distance) {
        if (destination == null) {
            throw new IllegalArgumentException(
                "Destination cannot be null."
            );
        }

        if (distance < 0) {
            throw new IllegalArgumentException(
                "Distance cannot be negative."
            );
        }

        this.destination = destination;
        this.distance = distance;
    }

    // Kuhaon ang destination location
    public CampusLocation getDestination() {
        return destination;
    }

    // Kuhaon ang distance
    public int getDistance() {
        return distance;
    }

    // Ipakita ang destination ug distance
    @Override
    public String toString() {
        return destination + " (" + distance + ")";
    }
}
