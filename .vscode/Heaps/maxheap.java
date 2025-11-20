//package .vscode.Heaps;
import java.util.Collection;
import java.util.Collections;
import java.util.PriorityQueue;

public class maxheap {
    public static void main(String args[]){
        // Max Heap
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        maxHeap.add(40);
        maxHeap.add(10);
        maxHeap.add(30);
        maxHeap.add(20);

        System.out.println("Max Heap elements (polling):");
        while (!maxHeap.isEmpty()) {//jab tak maxheap empty na ho tab tak 
            System.out.println(maxHeap.poll()); // largest first
        }
    }  
}
