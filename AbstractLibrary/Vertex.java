package AbstractLibrary;


import java.util.HashSet;
import java.util.Set;

public class Vertex<E>  {


    private final E value;
    private Set<Vertex<E>> neighbors;

    

    

    /**
     * 
     * @param value value in constructor.
     */
    public Vertex(E value) {
        this.value = value;
        this.neighbors= new HashSet<>();
    }

  
    /**
     * 
     * @param neighbor another vertex<e> as neighbor of original.
     */
    public void connect(Vertex<E> neighbor) {
        neighbors.add(neighbor);

        
    }
    /**
     * 
     * @param vertex checking if vertex is connecting.
     * @return true if connected, false otherwise.
     */
    public boolean connected(Vertex<E> vertex) {
        return neighbors.contains(vertex);
    }

    

  /**
   * 
   * @return size
   */
    public int size() {
        return neighbors.size();
    }
    /**
     * @return String formatted.
     */
    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();

        builder.append(value + " | ");

        if (neighbors.size()== 0) {
            builder.append("empty");


        }
        else {
            boolean first=true;

            for (Vertex<E> neighbor : neighbors) {
                
                if (! first) {
                    builder.append(", ");
                    
                    
                
            }
            builder.append(neighbor.getValue());
            first=false;
        }}
    
    return builder.toString();
        

    }
    /**
     * 
     * @return value.
     */
    public E getValue() {
        return value;
    }
    /**
     * 
     * @return neighbors of vertex.
     */
    public Set<Vertex<E>> getNeighbors() {
        return neighbors;
    }
    /**
     * 
     * @param args commmand-line args unused.
     */
    public static void main(String[] args) {
        Vertex<String> one=new Vertex<>("hi");
        Vertex<String> two=new Vertex<>("hi you");
        Vertex<String> three=new Vertex<>("dog");


        one.connect(two);
        one.connect(three);

        System.out.println(one);
    }//d

    
    
}

