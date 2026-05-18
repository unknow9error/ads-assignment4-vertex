import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class DijkstraSearch<V> extends Search<V> {
    private final Map<Vertex<V>, Double> distances;

    public DijkstraSearch(WeightedGraph<V> graph, V sourceData) {
        super(graph, sourceData);
        this.distances = new LinkedHashMap<>();
        dijkstra();
    }

    private void dijkstra() {
        PriorityQueue<VertexDistance<V>> priorityQueue = new PriorityQueue<>();

        for (Vertex<V> vertex : graph.getVertices()) {
            distances.put(vertex, Double.POSITIVE_INFINITY);
        }

        distances.put(source, 0.0);
        priorityQueue.add(new VertexDistance<>(source, 0.0));

        while (!priorityQueue.isEmpty()) {
            VertexDistance<V> currentDistance = priorityQueue.poll();
            Vertex<V> current = currentDistance.vertex();

            if (currentDistance.distance() > distances.get(current)) {
                continue;
            }

            for (Map.Entry<Vertex<V>, Double> entry : current.getAdjacentVertices().entrySet()) {
                Vertex<V> neighbor = entry.getKey();
                double weight = entry.getValue();
                double newDistance = distances.get(current) + weight;

                if (newDistance < distances.get(neighbor)) {
                    distances.put(neighbor, newDistance);
                    edgeTo.put(neighbor, current);
                    priorityQueue.add(new VertexDistance<>(neighbor, newDistance));
                }
            }
        }

        for (Map.Entry<Vertex<V>, Double> entry : distances.entrySet()) {
            if (!entry.getValue().isInfinite()) {
                marked.add(entry.getKey());
            }
        }
    }

    public double distanceTo(V destinationData) {
        Vertex<V> destination = graph.getVertex(destinationData);
        if (destination == null) {
            return Double.POSITIVE_INFINITY;
        }
        return distances.getOrDefault(destination, Double.POSITIVE_INFINITY);
    }

    public Map<V, Double> getDistances() {
        Map<V, Double> result = new LinkedHashMap<>();
        for (Map.Entry<Vertex<V>, Double> entry : distances.entrySet()) {
            result.put(entry.getKey().getData(), entry.getValue());
        }
        return Collections.unmodifiableMap(result);
    }

    private record VertexDistance<V>(Vertex<V> vertex, double distance)
            implements Comparable<VertexDistance<V>> {
        @Override
        public int compareTo(VertexDistance<V> other) {
            return Double.compare(distance, other.distance);
        }
    }
}

