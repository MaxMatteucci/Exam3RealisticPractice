package AbstractLibrary;


//*
// Max Matteucci SWEN 601 */
public interface Visitor<T> { //interface visitor
    void visit(BinaryNode<T> node);
    
}

