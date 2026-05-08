import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class DijkstraSearch<V> extends Search<V> {
    private final Map<V, Double> distTo;

    public DijkstraSearch(WeightedGraph<V> graph, V source) {
        super(source);
        distTo = new HashMap<>();

        for (Vertex<V> v : graph.getVertices()) {
            distTo.put(v.getData(), Double.POSITIVE_INFINITY);
        }
        distTo.put(source, 0.0);

        dijkstra(graph, source);
    }

    private void dijkstra(WeightedGraph<V> graph, V source) {
        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingDouble(n -> n.distance));
        pq.add(new Node(source, 0.0));

        while (!pq.isEmpty()) {
            Node current = pq.poll();
            V v = current.vertex;

            // Skip if we already processed a shorter path to this node
            if (marked.contains(v)) continue;
            marked.add(v);

            Vertex<V> vertex = graph.getVertex(v);
            if (vertex == null) continue;

            for (Map.Entry<Vertex<V>, Double> entry : vertex.getAdjacentVertices().entrySet()) {
                V w = entry.getKey().getData();
                double weight = entry.getValue();

                if (distTo.get(v) + weight < distTo.get(w)) {
                    distTo.put(w, distTo.get(v) + weight);
                    edgeTo.put(w, v);
                    pq.add(new Node(w, distTo.get(w)));
                }
            }
        }
    }

    // Inner class to handle fast queue priority comparisons
    private class Node {
        V vertex;
        double distance;

        Node(V vertex, double distance) {
            this.vertex = vertex;
            this.distance = distance;
        }
    }
}