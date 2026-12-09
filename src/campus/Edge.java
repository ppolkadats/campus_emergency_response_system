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

    public CampusLocation getDestination() {
        return destination;
    }

    public int getDistance() {
        return distance;
    }

    @Override
    public String toString() {
        return destination + " (" + distance + ")";
    }
}
