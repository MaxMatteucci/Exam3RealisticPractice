package AbstractLibrary;

public interface Stack<E> { //stack interface for arraystack & nodestack
    int size();
    E peek();
    E pop();
    void push(E element);
    
}

