package AbstractLibrary;



public class Node<E> {
    private E value;
    private Node<E> next;

    /**
     * 
     * @param value value of node.
     */
    public Node(E value) {
        this.value = value;
        this.next = next;
    }

    /**
     * 
     * @return value (getter)
     */
    public E getValue() {
        return value;
    }

    /**
     * 
     * @param value value to set.
     */
    public void setValue(E value) {
        this.value = value;
    }

    /**
     * 
     * @return next
     */
    public Node<E> getNext() {
        return next;
    }

    /**
     * 
     * @param next setting next value
     */
    public void setNext(Node<E> next) {
        this.next = next;
    }


    @Override
    /**
     * @return string format.
     */
    public String toString() {
        return value + " -> " + next;
    }
/**
 * 
 * @param args command-line args unused.
 */
    public static void main(String[] args) {
        Node<String> a = new Node<>("a");
        Node<String> b = new Node<>("b");
        Node<String> c = new Node<>("c");

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        a.setNext(b);
        b.setNext(c);
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);

    }
    
    

    



    
}

