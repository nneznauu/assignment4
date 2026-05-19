import java.util.*;

public class Task2 {

    public static void run(Graph graph, char startNode) {
        System.out.println("Executing Task 2: Search & Traversal");
        System.out.println("Starting Node: " + startNode);

        System.out.print("DFS Traversal: ");
        dfs(graph, startNode);
        System.out.println(); // перенос строки

        System.out.print("BFS Traversal: ");
        bfs(graph, startNode);
        System.out.println("\n----------------------\n");
    }

    private static void dfs(Graph graph, char startNode) {
        Set<Character> visited = new HashSet<>();
        dfsHelper(graph, startNode, visited);
    }

    private static void dfsHelper(Graph graph, char current, Set<Character> visited) {
        visited.add(current);
        System.out.print(current + " ");

        List<Edge> neighbors = graph.getAdjacencyList().get(current);
        if (neighbors != null) {
            for (Edge edge : neighbors) {
                if (!visited.contains(edge.target)) {
                    dfsHelper(graph, edge.target, visited);
                }
            }
        }
    }

    private static void bfs(Graph graph, char startNode) {
        Set<Character> visited = new HashSet<>();
        Queue<Character> queue = new LinkedList<>();

        visited.add(startNode);
        queue.add(startNode);

        while (!queue.isEmpty()) {
            char current = queue.poll();
            System.out.print(current + " ");

            List<Edge> neighbors = graph.getAdjacencyList().get(current);
            if (neighbors != null) {
                for (Edge edge : neighbors) {
                    if (!visited.contains(edge.target)) {
                        visited.add(edge.target);
                        queue.add(edge.target);
                    }
                }
            }
        }
    }
}