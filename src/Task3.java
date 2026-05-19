import java.util.*;

public class Task3 {

    static class NodeDistance {
        char node;
        int distance;

        public NodeDistance(char node, int distance) {
            this.node = node;
            this.distance = distance;
        }
    }

    public static void run(Graph graph, char startNode) {
        System.out.println("Executing Task 3: Shortest Path (Dijkstra)");
        System.out.println("Source Node (S): " + startNode);

        Map<Character, List<Edge>> adjList = graph.getAdjacencyList();

        Map<Character, Integer> distances = new HashMap<>();

        Map<Character, Character> previousNodes = new HashMap<>();

        for (char vertex : adjList.keySet()) {
            distances.put(vertex, Integer.MAX_VALUE);
        }
        distances.put(startNode, 0);

        PriorityQueue<NodeDistance> pq = new PriorityQueue<>(Comparator.comparingInt(nd -> nd.distance));
        pq.add(new NodeDistance(startNode, 0));

        while (!pq.isEmpty()) {
            NodeDistance current = pq.poll();
            char u = current.node;

            if (current.distance > distances.get(u)) {
                continue;
            }

            List<Edge> neighbors = adjList.get(u);
            if (neighbors != null) {
                for (Edge edge : neighbors) {
                    char v = edge.target;
                    int weight = edge.weight;
                    int newDist = distances.get(u) + weight;

                    if (newDist < distances.get(v)) {
                        distances.put(v, newDist);
                        previousNodes.put(v, u);
                        pq.add(new NodeDistance(v, newDist));
                    }
                }
            }
        }

        System.out.println("\nShortest paths from " + startNode + ":");
        for (char target : new TreeSet<>(adjList.keySet())) {
            if (distances.get(target) == Integer.MAX_VALUE) {
                System.out.println(target + ": Unreachable");
            } else {
                System.out.print(target + " (Distance: " + distances.get(target) + ") Path: ");
                printPath(target, previousNodes);
                System.out.println();
            }
        }
    }

    private static void printPath(char target, Map<Character, Character> previousNodes) {
        if (!previousNodes.containsKey(target)) {
            System.out.print(target);
            return;
        }
        printPath(previousNodes.get(target), previousNodes);
        System.out.print(" -> " + target);
    }
}