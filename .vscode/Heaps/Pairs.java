//package .vscode.Heaps;
import java.util.*;

public class Pairs {

    int key;
    int value;

    Pairs(int key, int value){
        this.key = key;
        this.value = value;
    }
    public static void main(String args[]){
      // Min Heap on 'value'
        PriorityQueue<Pairs> pq = new PriorityQueue<>((a, b) -> a.value - b.value);

        pq.add(new Pairs(1, 50));
        pq.add(new Pairs(2, 30));
        pq.add(new Pairs(3, 40));

        while (!pq.isEmpty()) {
            Pairs p = pq.poll();
            System.out.println("Key: " + p.key + ", Value: " + p.value);
        }
    }  
}
