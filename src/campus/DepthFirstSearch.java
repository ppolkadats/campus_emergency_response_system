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

        private static void dfs(
                CampusGraph graph,
                CampusLocation current,
                Set<CampusLocation> visited) {

            visited.add(current);

            for (Edge edge : graph.getNeighbors(current)) {

                CampusLocation neighbor = edge.getDestination();

                if (!visited.contains(neighbor)) {
                    dfs(graph, neighbor, visited);
                }
            }
        }
    }
