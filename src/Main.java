public class Main {
    public static void main(String[] args) {
        WeightedGraph<String> graph = new WeightedGraph<>(false);

        graph.addEdge("Almaty", "Astana", 871);
        graph.addEdge("Almaty", "Shymkent", 683);
        graph.addEdge("Shymkent", "Taraz", 180);
        graph.addEdge("Taraz", "Astana", 980);
        graph.addEdge("Astana", "Karaganda", 214);
        graph.addEdge("Karaganda", "Pavlodar", 440);
        graph.addEdge("Shymkent", "Kyzylorda", 506);
        graph.addEdge("Kyzylorda", "Aktobe", 930);
        graph.addEdge("Aktobe", "Astana", 1130);

        BreadthFirstSearch<String> bfs = new BreadthFirstSearch<>(graph, "Almaty");
        System.out.println("BFS path from Almaty to Pavlodar:");
        System.out.println(bfs.pathTo("Pavlodar"));

        DijkstraSearch<String> dijkstra = new DijkstraSearch<>(graph, "Almaty");
        System.out.println();
        System.out.println("Dijkstra shortest path from Almaty to Pavlodar:");
        System.out.println(dijkstra.pathTo("Pavlodar"));
        System.out.println("Distance: " + dijkstra.distanceTo("Pavlodar"));

        System.out.println();
        System.out.println("All shortest distances from Almaty:");
        for (var entry : dijkstra.getDistances().entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }
}

