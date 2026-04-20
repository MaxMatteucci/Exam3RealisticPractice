package AbstractLibrary;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class AdjacencyGraph<E> implements Graph<E> {
    private final Map<E, Vertex<E>> vertices;

    

    public AdjacencyGraph() {
        this.vertices = new HashMap<>();
    }
    /**
     * @param value to add.
     */
    @Override
    public void add(E value) {
        vertices.put(value, new Vertex<>(value));
    }

    /**
     * 
     * @param value value to compare
     * @return true if contains, false otherwise.
     */
    public boolean contains(E value) {
        return vertices.containsKey(value);
    }
    /**
     * @param a connecting vert a
     * @param b connecting vert b
     */
    @Override
    public void connect(E a, E b) {
        Vertex<E> vertexA = vertices.get(a);
        Vertex<E> vertexB = vertices.get(b);

        vertexA.connect(vertexB);
        vertexB.connect(vertexA);
    }
    /**
     * @param a checking if a connected.
     * @param b checking if b connected.
     * @return true if connected false otherwise.
     */
    @Override
    public boolean isConnected(E a, E b) {
        Vertex<E> vertexA = vertices.get(a);
        Vertex<E> vertexB = vertices.get(b);

        return vertexA.connected(vertexB);
    }
    /**
     * @return size
     */
    @Override
    public int size() {
        return vertices.size();
    }

    /**
     * @param start first location on graph.
     * @param end final location on graph.
     * @return paht start -> end
     */
    @Override
    public List<E> breadthFirstSearch(E start, E end) {
        Vertex<E> startVertex = vertices.get(start);
        Vertex<E> endVertex = vertices.get(end);

        LinkedList<Vertex<E>> queue = new LinkedList<>();
        Map<Vertex<E>, Vertex<E>> previous = new HashMap<>();

        previous.put(startVertex, null);
        queue.add(startVertex);

        while (!queue.isEmpty()) {
            Vertex<E> current = queue.remove();

            if (current == endVertex) {
                break;
            }

            for (Vertex<E> neighbor : current.getNeighbors()) {
                if (!previous.containsKey(neighbor)) {
                    previous.put(neighbor, current);
                    queue.add(neighbor);
                }
            }
        }

        List<E> path = null;

        if (previous.containsKey(endVertex)) {
            path = new ArrayList<>();
            Vertex<E> current = endVertex;
            while (current != null) {
                path.add(0, current.getValue());
                current = previous.get(current);
            }
        }

        return path;
    }
    /**
     * 
     * @param args command line args unused.
     */
    public static void main(String[] args) {
        Graph<String> graph = new AdjacencyGraph<>();

        graph.add("A");
        graph.add("B");
        graph.add("C");
        graph.add("D");
        graph.add("E");
        graph.add("F");
        graph.add("G");
        graph.add("H");

        graph.add("I");
        graph.add("J");
        graph.add("K");

        graph.connect("A", "B");
        graph.connect("A", "C");
        graph.connect("B", "A");
        graph.connect("B", "D");
        graph.connect("B", "E");
        graph.connect("C", "A");
        graph.connect("C", "D");
        graph.connect("C", "E");
        graph.connect("C", "H");
        graph.connect("D", "B");
        graph.connect("D", "C");
        graph.connect("D", "F");
        graph.connect("E", "B");
        graph.connect("E", "C");
        graph.connect("E", "F");
        graph.connect("F", "D");
        graph.connect("F", "E");
        graph.connect("G", "F");
        graph.connect("H", "C");

        graph.connect("I", "J");
        graph.connect("I", "K");
        graph.connect("J", "I");
        graph.connect("J", "K");
        graph.connect("K", "I");
        graph.connect("K", "J");

        System.out.println(graph.breadthFirstSearch("A", "G"));
    }
    
}
