//package .vscode.Stack.java.Slidingwindow.java;
import java.util.*;
public class fruits {
    public static void main (String args[]){
        int num [] = {1,2,3,2,2};
        //there is only two baskets 
        System.out.println("Maximum fruits is stored by two buckets are := " + maximfruits(num, 0));

    }

    public static int maximfruits(int nums[] , int k){
        HashMap <Integer,Integer> freqmp = new HashMap<>();

        int right = 0;
        int left = 0;
        int maxfruits = 0;
        while(right < nums.length)
        {
           freqmp.put(nums[right], freqmp.getOrDefault(nums[right],0) +1);
           while(freqmp.size() > 2)
           {
              freqmp.put(nums[left], freqmp.get(nums[left]) - 1);
              if(freqmp.get(nums[left]) == 0)
              {
                 freqmp.remove(nums[left]);

              }
              left++;
           }
           maxfruits = Math.max(maxfruits, right - left + 1);
           right++;
        }
        return maxfruits;

    }
    
}
