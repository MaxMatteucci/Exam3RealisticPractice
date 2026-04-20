import java.util.Map;
import java.util.PriorityQueue;
import java.util.TreeMap;
import java.util.Arrays;

public class TopKFrequent {

    public static int[] topK(int[] nums, int k) {
        Map<Integer,Integer> freqMap=new TreeMap<>();

        for (int i=0; i<nums.length; i++) {
            if (freqMap.containsKey(nums[i])) {
                freqMap.put(nums[i], freqMap.get(nums[i])+1);
            }
            else {
                freqMap.put(nums[i], 1);
            }
        }

        PriorityQueue<Integer> freqCheck= new PriorityQueue<>();

        for (int key:freqMap.keySet()) {
            freqCheck.add(freqMap.get(key));
        }

        int[] finalArray= new int[k];

        for (int i=0; i<finalArray.length;i++) {
            finalArray[i]=freqCheck.remove();
        }
        
        return finalArray;




    }

    public static void main(String[] args) {
        int[] nums={2,3,3,3,3,3,4,4,4,4};
        int k=2;

        int[] finalArray=topK(nums, k);

        for (int i=0; i<finalArray.length; i++) {
            System.out.println(finalArray[i]);
        }

    }


    
}
