import AbstractLibrary.BinaryNode;
import AbstractLibrary.StringifyVisitor;
import AbstractLibrary.Visitor;

public class BinarySearch {


   
    

    public static void main(String[] args) {

        int[] nums={5,15,3,7,12,18};
        

        BinaryNode<Integer> tree= new BinaryNode<>(10);

        for (int i=0; i<nums.length; i++) {
            tree.binaryInsert(nums[i]);
        }
        Visitor<Integer> visitor=new StringifyVisitor<>();
        System.out.println(tree.binarySearch(7));
        System.out.println(tree.binarySearch(13));
        tree.infixTraversal(visitor);
        System.out.println(visitor);
        
        System.out.println(tree.toString());

        
    }}
    

