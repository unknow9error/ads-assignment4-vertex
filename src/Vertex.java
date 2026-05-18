import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public class Vertex<V> {
    private final V data;
    private final Map<Vertex<V>, Double> adjacentVertices;

    public Vertex(V data) {
        this.data = Objects.requireNonNull(data, "Vertex data cannot be null");
        this.adjacentVertices = new LinkedHashMap<>();
    }

    public V getData() {
        return data;
    }

    public Map<Vertex<V>, Double> getAdjacentVertices() {
        return Collections.unmodifiableMap(adjacentVertices);
    }

    public void addAdjacentVertex(Vertex<V> destination, double weight) {
        Objects.requireNonNull(destination, "Destination vertex cannot be null");
        if (Double.isNaN(weight) || weight < 0) {
            throw new IllegalArgumentException("Weight must be a non-negative number");
        }
        adjacentVertices.put(destination, weight);
    }

    public Double getWeight(Vertex<V> destination) {
        return adjacentVertices.get(destination);
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof Vertex<?> vertex)) {
            return false;
        }
        return data.equals(vertex.data);
    }

    @Override
    public int hashCode() {
        return data.hashCode();
    }

    @Override
    public String toString() {
        return String.valueOf(data);
    }
}

