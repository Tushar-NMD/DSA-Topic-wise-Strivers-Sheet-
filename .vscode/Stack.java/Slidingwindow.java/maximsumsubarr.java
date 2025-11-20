//package .vscode.Stack.java.Slidingwindow.java;
import java.util.*;
public class maximsumsubarr {
    public static void main(String args[]){
    int arr[] = {1,5,4,2,9,9,9}, k = 3;

    /*all the elements of subarray must be distinct*/
    /*the length of subarray is k*/
    System.out.println(maxisumsubarray(arr, k));

    }
    public static long maxisumsubarray(int arr[] , int k){
    HashMap <Integer,Integer> freqhMap = new HashMap<>();
        long window = 0;
        int left = 0;
        long maxSum = 0;
        for(int right = 0; right < arr.length; right++)
        {
           freqhMap.put(arr[right], freqhMap.getOrDefault(arr[right],0) + 1);
           window = window + arr[right];
           while(freqhMap.get(arr[right]) > 1)
           {
              freqhMap.put(arr[left], freqhMap.get(arr[left]) - 1);
              
              window = window - arr[left];
              left++;
           }
           while (right - left + 1 == k) {
            maxSum = Math.max(maxSum, window);
            window =window - arr[left];
            freqhMap.put(arr[left], freqhMap.get(arr[left]) - 1);
            left++;
        }
        }
        return maxSum; 

    }
    
}
