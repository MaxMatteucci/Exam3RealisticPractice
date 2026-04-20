package AbstractLibrary;

public class NodeQueue<E> implements Queue<E> {

    private Node<E> front;
    private Node<E> back;
    private int size;

    @Override
    /**
     * @param element element which to add to the queue.
     */
    public void enqueue(E element) {
        Node<E> node = new Node<>(element);


        if (front == null) {
            front= node;
            back=node;
        }
        else {
            back.setNext(node);
            back=node;
        }
        size++;
    }
/**
 * dequeuing first element
 */
    @Override
    public E dequeue() {

        E element = front.getValue();
        front=front.getNext();
        size--;
    
    if (front==null) {
        back= null;
    }
    return element;
    }

    @Override
    /**
     * @return value at front.
     */
    public E peek() {
        if (front==null) {
            return null;
        }
        else{
        return front.getValue();
    }
    }
    /**
     * @return size
     */
    @Override
    public int size() {
    
        return size;
    }

    @Override
    /**
     * @return formatted string.
     */
    public String toString() {
        if (front==null) {
            return "<empty>";
        }
        else {
            return front.toString();
        }
    }

    
}


