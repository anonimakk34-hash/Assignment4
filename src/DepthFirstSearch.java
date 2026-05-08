public class DepthFirstSearch<V> extends Search<V> {

    public DepthFirstSearch(UnweightedGraph<V> graph, V source) {
        super(source);
        dfs(graph, source);
    }

    private void dfs(UnweightedGraph<V> graph, V current) {
        marked.add(current);
        Vertex<V> vertex = graph.getVertex(current);

        if (vertex == null) return;

        for (Vertex<V> w : vertex.getAdjacentVertices().keySet()) {
            V wData = w.getData();
            if (!marked.contains(wData)) {
                edgeTo.put(wData, current);
                dfs(graph, wData);
            }
        }
    }
}