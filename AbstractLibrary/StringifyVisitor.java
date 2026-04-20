package AbstractLibrary;


//*
// Max Matteucci SWEN 601 */

public class StringifyVisitor<T> implements Visitor<T> {
    private StringBuilder result;


//DID NOT ADD A SEPERATE TEST SUITE, TESTED IN BinaryNodeTest as that is where this is used.

    /**
     *@param node node which to visit.
     */
    @Override
    public void visit(BinaryNode<T> node) {
        result.append(node.getValue() + " ");
    }

    public StringifyVisitor() {
        result=new StringBuilder();
    }
    /**
     * @return String in format.
     */
    @Override
    public String toString() {
        return result.toString().trim();
    }


    
}

