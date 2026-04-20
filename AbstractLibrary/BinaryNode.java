package AbstractLibrary;



import java.util.Comparator;
/**
 * Max Matteucci SWEN 601
 */

public class BinaryNode<T> {
    //binary node works on different types, will show in test.

    private T value;
    private BinaryNode<T> left;
    private BinaryNode<T> right;
    private Comparator<T> comparator;


    public BinaryNode(T value, Comparator<T> comparator) {
        this.value = value;
        this.comparator=comparator;
        this.left=null;
        this.right=null;
    }

    public BinaryNode(T value) {
        this.value = value;
        this.comparator=null;
        this.left=null;
        this.right=null;
    }

    /**
     * 
     * @return value
     */
    public T getValue() {
        return value;
    }

    /**
     * 
     * @param value value to set.
     */
    public void setValue(T value) {
        this.value = value;
    }

    /**
     * 
     * @return return left of node.
     */
    public BinaryNode<T> getLeft() {
        return left;
    }

    /**
     * 
     * @param left setting left of node.
     */
    public void setLeft(BinaryNode<T> left) {
        this.left = left;
    }

    /**
     * 
     * @return right of node.
     */
    public BinaryNode<T> getRight() {
        return right;
    }

    /**
     * 
     * @param right set right of node.
     */
    public void setRight(BinaryNode<T> right) {
        this.right = right;
    }
    /**
     * 
     * @param target to search for.
     * @return true if in, false if not.
     */
    public boolean search(T target) {
        if ( value.equals(target)) {
            return true;
        }
        else if (left != null && left.search(target))
            {
            return true;
        }
        else if (right != null && right.search(target)) {
            return true;
        }
        return false;
    

    }
    /**
     * 
     * @param target target to search for
     * @return true if in, false if not.
     */
    public boolean binarySearch(T target) {
        if (compare(target, this.value) == 0) {
            return true;
        }

        else if (compare(target, this.value) < 0) {
            return left !=null && left.binarySearch(target);
        }
        else {
            return right !=null && right.binarySearch(target);
        }
        
    

    }
    /**
     * 
     * @param value value to binary insert.
     */
    public void binaryInsert(T value) {
        if (compare(value,this.value) < 0) {
            if (left==null) {
                left=new BinaryNode<T>(value, comparator);
            }

            else {
                left.binaryInsert(value);
            }
        }
        else {
            if (right==null) {
                right=new BinaryNode<T>(value, comparator);
            }
            else {
                right.binaryInsert(value);
            }
        }
            
       

    }
    /**
     * 
     * @param visitor the visitor used to process each respective node.
     */
    public void infixTraversal(Visitor<T> visitor) {
        if (left != null) {
            left.infixTraversal(visitor);
        }

        visitor.visit(this);

        if (right!=null) {
            right.infixTraversal(visitor);
        }

    }
    /**
     * 
     * @param a first element to compare.
     * @param b second element to compare.
     * @return whether less than, greater than or equal to.
     */
    private int compare (T a, T b) {
        if (comparator!=null) {
            return comparator.compare(a,b);
        } else
        {Comparable<T> ca= (Comparable<T>) a;
            return ca.compareTo(b);
        }
        
    }





    /**
     * @return string in toString format.
     */
    @Override
    public String toString() {
        return "{value=<" + value + ">, left=<" + left + ">, right=" + right + ">}";
    }



    public static void main(String[] args) {
        


    }
       

    

    
    
}

