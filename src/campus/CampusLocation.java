package campus;

import java.util.Objects;

public class CampusLocation {

    private String name;

    public CampusLocation(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof CampusLocation)) return false;

        CampusLocation other = (CampusLocation) obj;
        return Objects.equals(name, other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}