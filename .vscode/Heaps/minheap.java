//package .vscode.Heaps;
//| Heap Type | How to Create                                     |
//| --------- | ------------------------------------------------- |
//| Min Heap  | `new PriorityQueue<>()`                           |
//| Max Heap  | `new PriorityQueue<>(Collections.reverseOrder())` |
//| Custom    | `new PriorityQueue<>((a, b) -> customCompare)`    |

import java.util.PriorityQueue;

public class minheap {
    public static void main(String args[]){
        PriorityQueue<Integer> minheap = new PriorityQueue<>();

        minheap.add(40);
        minheap.add(30);
        minheap.add(20);
        minheap.add(10);

        while(!minheap.isEmpty())
        {
           System.out.println(minheap.poll());
        }

    }
    
}
