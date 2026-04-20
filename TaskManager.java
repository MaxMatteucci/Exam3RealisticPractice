import AbstractLibrary.MyHeap;

public class TaskManager {
    private MyHeap<Integer> heap;

    public TaskManager() {
        heap = new MyHeap<>(new Object[100], 0, null);
    }

    public void addTask(int priority) {
        heap.add(priority); //min heap by default
    }

    public int nextTask() {
        if (heap.size() != 0) {
            return heap.remove();
        }
        else {
            return -1;
        }
    }

    public int peakTask() {
        if (heap.size() != 0) {
            int temp=heap.remove();
            heap.add(temp);
            return temp;

        }
        else {
            return -1;
        }
    }

    public int totalTasks() {
        return heap.size();
    }

    public static void main(String[] args) {
        TaskManager heap = new TaskManager();

        heap.addTask(4);
        heap.addTask(2);
        heap.addTask(1);

        System.out.println(heap.totalTasks());

        System.out.println(heap.peakTask());
        System.out.println(heap.nextTask());
        System.out.println(heap.peakTask());
        System.out.println(heap.totalTasks());


    }



    


    
}
