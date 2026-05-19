
public class Edge {
    char target;
    int weight;

    public Edge(char target, int weight) {
        this.target = target;
        this.weight = weight;
    }

    @Override
    public String toString() {
        return "(" + target + ", " + weight + ")";
    }
}