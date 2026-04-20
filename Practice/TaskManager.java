package Practice;

import java.util.PriorityQueue;

public class TaskManager {

    private PriorityQueue<Integer> heap;

    public TaskManager() {
        heap=new PriorityQueue<>();
    }

    public void addTask(int priority) {
        heap.add(priority);

    }

    public int nextTask() {
        return heap.remove();
    }

     public int peekTask() {
        return heap.peek();
    }

    public int totalTasks() {
        return heap.size();
    }

    
    
}

