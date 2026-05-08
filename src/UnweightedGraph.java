import java.util.HashMap;
import java.util.Map;

public class UnweightedGraph<V> {
    private final boolean directed;
    private final Map<V, Vertex<V>> vertices;

    public UnweightedGraph(boolean directed) {
        this.directed = directed;
        this.vertices = new HashMap<>();
    }

    public void addVertex(V data) {
        vertices.putIfAbsent(data, new Vertex<>(data));
    }

    public void addEdge(V source, V dest) {
        addVertex(source);
        addVertex(dest);

        Vertex<V> vSource = vertices.get(source);
        Vertex<V> vDest = vertices.get(dest);


        vSource.addAdjacentVertex(vDest, 1.0);

        if (!directed) {
            vDest.addAdjacentVertex(vSource, 1.0);
        }
    }

    public Vertex<V> getVertex(V data) {
        return vertices.get(data);
    }

    public Iterable<Vertex<V>> getVertices() {
        return vertices.values();
    }
}