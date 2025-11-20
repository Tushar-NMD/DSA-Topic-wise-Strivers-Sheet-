//package .vscode.Heaps;

import java.util.Collection;
import java.util.PriorityQueue;
import java.util.Collections;

public class kthsmallest {
        
     public static int findthesmallestkth(int array[] , int k){
      PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
     for(int i = 0; i < array.length; i++)
     {
        pq.add(array[i]);
        
        if(pq.size() > k)
        {
           pq.poll(); 
        }
     }
     return pq.peek();

     }
    public static void main(String args[]){
        int array [] = {7, 10, 4, 3, 20, 15};
        int k = 3;
        System.out.println(findthesmallestkth(array, k));
    }
    
}
