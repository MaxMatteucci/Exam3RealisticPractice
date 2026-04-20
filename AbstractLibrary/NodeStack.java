package AbstractLibrary;



public class NodeStack<E> implements Stack<E> {
    private Node<E> top;
    private int size=0;
   
    public NodeStack() {
        this.top = null;
    }

    @Override
    /**
     * @return size of stack.
     */
    public int size() {
   
        
        return size;
        
        
    }

    @Override
    /**
     * @param element to be pushed.
     */
    public void push(E element) {
        Node<E> node= new Node<>(element);
        node.setNext(top);
        top=node;
        size++;

   
    }

    @Override
    /**
     * @return element at top of stack.
     */
    public E peek() {
        E element=top.getValue();
        return element;
        
    }

    @Override
    /**
     * @return element at top of stack, also removes said element.
     */
    public E pop() {
        E element=top.getValue();
        Node<E> next= top.getNext();
        top=next;
        size--;
        return element;
        
    }
    
    /**
     * @return formatted string.
     */
    @Override
    public String toString() {
        if (top==null) {
            return "<empty>";
        }
        else {
            return top.toString();
        }
    }

/**
 * 
 * @param args command-line args unused.
 */
    public static void main(String[] args) {
        Stack<String> stack= new NodeStack<>();
        System.out.println(stack);
        stack.push("abc");
        System.out.println(stack.size());
        stack.push("def");
        System.out.println(stack.size());
        stack.push("ghi");
        System.out.println(stack.size());

        System.out.println(stack);

        while (stack.size()!=0) {
            String element = stack.pop();
            System.out.println(element);
            System.out.println(stack.size());
        


        }}}
     
            
        




    


