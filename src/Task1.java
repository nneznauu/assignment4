public class Task1 {

    public static Graph run() {
        System.out.println("Executing Task 1: Graph Representation...");
        Graph graph = new Graph();

        char[] vertices = {'A', 'B', 'C', 'D', 'E', 'F', 'G'};
        for (char v : vertices) {
            graph.add_vertex(v);
        }

        graph.add_edge('A', 'B', 8);
        graph.add_edge('A', 'C', 15);
        graph.add_edge('A', 'E', 11);
        graph.add_edge('A', 'G', 8);
        graph.add_edge('B', 'C', 13);
        graph.add_edge('B', 'E', 13);
        graph.add_edge('C', 'D', 3);
        graph.add_edge('D', 'E', 15);
        graph.add_edge('D', 'F', 15);

        graph.printGraph();

        return graph;
    }
}