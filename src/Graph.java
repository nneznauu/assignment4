import java.util.*;

public class Graph {
    private Map<Character, List<Edge>> adjacencyList;

    public Graph() {
        this.adjacencyList = new HashMap<>();
    }

    public void add_vertex(char v) {
        adjacencyList.putIfAbsent(v, new ArrayList<>());
    }

    public void add_edge(char u, char v, int weight) {
        add_vertex(u);
        add_vertex(v);

        adjacencyList.get(u).add(new Edge(v, weight));
        adjacencyList.get(v).add(new Edge(u, weight));
    }

    public void printGraph() {
        System.out.println("--- Adjacency List ---");
        for (char vertex : adjacencyList.keySet()) {
            System.out.print("Vertex " + vertex + ": ");
            System.out.println(adjacencyList.get(vertex));
        }
        System.out.println("----------------------\n");
    }

    public Map<Character, List<Edge>> getAdjacencyList() {
        return adjacencyList;
    }
}