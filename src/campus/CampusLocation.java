package campus;

import java.util.Objects;

public class CampusLocation {

    private String name;

    public CampusLocation(String name) {
        this.name = name;
    }

    // Kuhaon ang ngalan sa location
    public String getName() {
        return name;
    }

    // Ipakita ang ngalan sa location
    @Override
    public String toString() {
        return name;
    }

    // I check kung parehas ba ang duha ka campus locations
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof CampusLocation)) return false;

        CampusLocation other = (CampusLocation) obj;
        return Objects.equals(name, other.name);
    }

    // Gamiton ang name para base sa pag compare sa locations
    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}