import java.util.Map;
import java.util.PriorityQueue;
import java.util.TreeMap;

public class TopKFrequentSolution {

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

        PriorityQueue<Integer> freqCheck = new PriorityQueue<>(
            (a, b) -> {
                if (freqMap.get(a) < freqMap.get(b)) {
                    return -1;
                } else if (freqMap.get(a) > freqMap.get(b)) {
                    return 1;
                } else {
                    return 0;
                }
            }
        );

        for (int key:freqMap.keySet()) {
            freqCheck.add(key);
            if (freqCheck.size() > k) {
                freqCheck.remove();
            }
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