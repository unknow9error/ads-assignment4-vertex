import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public abstract class Search<V> {
    protected final WeightedGraph<V> graph;
    protected final Vertex<V> source;
    protected final Set<Vertex<V>> marked;
    protected final Map<Vertex<V>, Vertex<V>> edgeTo;

    protected Search(WeightedGraph<V> graph, V sourceData) {
        this.graph = Objects.requireNonNull(graph, "Graph cannot be null");
        this.source = graph.getVertex(sourceData);
        if (source == null) {
            throw new IllegalArgumentException("Source vertex does not exist: " + sourceData);
        }
        this.marked = new LinkedHashSet<>();
        this.edgeTo = new LinkedHashMap<>();
    }

    public boolean hasPathTo(V destinationData) {
        Vertex<V> destination = graph.getVertex(destinationData);
        return destination != null && marked.contains(destination);
    }

    public List<V> pathTo(V destinationData) {
        Vertex<V> destination = graph.getVertex(destinationData);
        if (destination == null || !hasPathTo(destinationData)) {
            return Collections.emptyList();
        }

        List<V> path = new ArrayList<>();
        for (Vertex<V> current = destination; current != null; current = edgeTo.get(current)) {
            path.add(current.getData());
            if (current.equals(source)) {
                break;
            }
        }
        Collections.reverse(path);
        return path;
    }

    public V getSource() {
        return source.getData();
    }
}

