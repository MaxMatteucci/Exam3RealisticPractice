package AbstractLibrary;


public interface Queue<E> { //stack interface for arrayqueue & nodequeue
    

    void enqueue(E element);
    E dequeue();
    E peek();
    int size();
}

