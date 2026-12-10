package campus;

import java.util.ArrayList;

public class SequentialSearch {

    // Searches for an incident using its ID
    public static Incident searchById(
            ArrayList<Incident> incidents, int id) {

        for (Incident incident : incidents) {

            if (incident.getId() == id) {
                return incident;
            }
        }

        // Return null if the incident is not found
        return null;
    }
}
