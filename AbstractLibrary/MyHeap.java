package AbstractLibrary;



import java.util.Comparator;
//*
// Max Matteucci SWEN 601 */

public class MyHeap<T> implements Heap<T> {
    private Object[] array;
    private int size;
    private Comparator<T> comparator;

    



    public MyHeap(Object[] array, int size, Comparator<T> comparator) { //constructor
        this.array = array;
        this.size = size;
        this.comparator = comparator;
    }
    /**
     * 
     * @param a a to compare of any time.
     * @param b b to compare 
     * @return  neg if a<b pos of a > b
     */
    private int compare(T a, T b) {
        if (comparator !=null) {
            return comparator.compare(a, b);
        }
        Comparable<T> ca=(Comparable<T>) a;
        return ca.compareTo(b);
    }
    /**
     * @param value value to add to heap.
     */
    @Override
    public void add(T value) {
        array[size]=value;
        siftUp(array, size);
        size++;
        
    }

    @Override
    public T remove() {
        if (size==0) {
            return null;
        }

        T removed=(T)array[0];
        array[0]=array[size-1];
        array[size-1]=null;
        size--;

        if (size>0) {
            siftDown(array, 0, size);
        }
        return removed; //null not 0 above
    }
    /**
     * @return size of heap.
     */
    @Override
    public int size() {
        return size;
    }
        /**
         * 
         * @param array of which to sift
         * @param index posiiton fixing.
         */
       public void siftUp(Object[] array, int index) {
        while (index>0) {
            int parent=(index-1)/2;

            if (compare((T)array[index], (T)array[parent])>=0) {
                break;

            }

            Object temp = array[index];
            array[index]=array[parent];
            array[parent]=temp;
            index=parent;
        }

    }
        /**
         * 
         * @param array to sift
         * @param index item to siftDown
         * @param size size of heap.
         */
    public void siftDown(Object[] array, int index, int size) {
        while (true) {


        int left= 2*index+1;
        int right=2*index+2;
        int smallest=index;

        if (left < size && compare((T)array[left], (T)array[smallest])<0) {
            smallest=left;
        }
        if (right < size && compare((T)array[right], (T)array[smallest])<0) {
            smallest=right;
        }
        if(smallest==index) {
            break;
        }
        Object temp=array[index];
        array[index]=array[smallest];
        array[smallest]=temp;
        index=smallest;

    }

    

    }
    
}

