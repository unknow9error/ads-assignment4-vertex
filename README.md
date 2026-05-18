# Assignment 4: Graphs

This project implements BFS and Dijkstra for an edge-weighted graph where each
`Vertex` stores its weighted adjacent vertices directly. There is no `Edge`
class.

## Files

- `Vertex.java` - vertex object with data and weighted adjacency map
- `WeightedGraph.java` - directed or undirected graph built from vertices
- `Search.java` - base class for path-search algorithms
- `BreadthFirstSearch.java` - BFS implementation
- `DijkstraSearch.java` - shortest path implementation
- `Main.java` - example usage

## Run

```bash
javac -d out src/*.java
java -cp out Main
```

