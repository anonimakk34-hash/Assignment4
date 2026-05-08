import java.util.LinkedList;
import java.util.Queue;

public class BreadthFirstSearch<V> extends Search<V> {

    public BreadthFirstSearch(UnweightedGraph<V> graph, V source) {
        super(source);
        bfs(graph, source);
    }

    private void bfs(UnweightedGraph<V> graph, V start) {
        Queue<V> queue = new LinkedList<>();
        marked.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            V v = queue.poll();
            Vertex<V> vertex = graph.getVertex(v);
            if (vertex == null) continue;

            for (Vertex<V> w : vertex.getAdjacentVertices().keySet()) {
                V wData = w.getData();
                if (!marked.contains(wData)) {
                    edgeTo.put(wData, v);
                    marked.add(wData);
                    queue.add(wData);
                }
            }
        }
    }
}