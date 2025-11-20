//package .vscode.2DArrays.java.twoDArray.SDESHEET;
import java.util.*;
public class lrgsrsbrrysumzro {
    public static void main (String args[]){
        int arr[] = {15, -2, 2, -8, 1, 7, 10, 23};
//your work is to find the largest subarray that has sum == 0
      System.out.println(zerosum(arr));
        
    }
  
   
public static int zerosum(int arr[]){
    HashMap<Integer,Integer> mp = new HashMap<>();
       
       int sum = 0;
       int maxi = 0;
       for(int i = 0; i<arr.length; i++)
       {
           sum = sum + arr[i];
           if(sum == 0)
           {
               //update the maxi
               maxi = i + 1;
           }
           if(mp.get(sum)!=null)
           {
               //updating the maxi if sum is finding
               maxi = Math.max(maxi, i - (mp.get(sum)));
           }else{
               mp.put(sum, i);
           }
           
       }
       return maxi;

}
    
}
