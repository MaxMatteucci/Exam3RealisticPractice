package AbstractLibrary;


import java.util.List;

public interface Graph<E> {

    //graph interface to define

    void add (E value);

    void connect(E a, E b);

    boolean isConnected(E a, E b);

    int size();

    List<E> breadthFirstSearch(E start, E end);



    
}
    

