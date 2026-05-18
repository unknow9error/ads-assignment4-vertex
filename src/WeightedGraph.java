import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public class WeightedGraph<V> {
    private final Map<V, Vertex<V>> vertices;
    private final boolean directed;

    public WeightedGraph() {
        this(false);
    }

    public WeightedGraph(boolean directed) {
        this.directed = directed;
        this.vertices = new LinkedHashMap<>();
    }

    public Vertex<V> addVertex(V data) {
        Objects.requireNonNull(data, "Vertex data cannot be null");
        return vertices.computeIfAbsent(data, Vertex::new);
    }

    public void addEdge(V source, V destination) {
        addEdge(source, destination, 1.0);
    }

    public void addEdge(V source, V destination, double weight) {
        Vertex<V> sourceVertex = addVertex(source);
        Vertex<V> destinationVertex = addVertex(destination);

        sourceVertex.addAdjacentVertex(destinationVertex, weight);
        if (!directed) {
            destinationVertex.addAdjacentVertex(sourceVertex, weight);
        }
    }

    public Vertex<V> getVertex(V data) {
        return vertices.get(data);
    }

    public Collection<Vertex<V>> getVertices() {
        return Collections.unmodifiableCollection(vertices.values());
    }

    public Map<Vertex<V>, Double> getAdjacentVertices(V data) {
        Vertex<V> vertex = getVertex(data);
        if (vertex == null) {
            return Collections.emptyMap();
        }
        return vertex.getAdjacentVertices();
    }

    public int size() {
        return vertices.size();
    }

    public boolean isDirected() {
        return directed;
    }
}

