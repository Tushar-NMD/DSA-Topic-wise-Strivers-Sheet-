//ackage .vscode.Stack.java.Slidingwindow.java;
import java.util.*;
public class maxlegth {
    public static void main(String args[]){
        //find the maxlegth subaaray which is less than or equall to the k
     int nums[] = {1,2,3,1,2,3,1,2};

     int k = 2;

     System.out.println("The maximum length subarray is  : "+ maxsubarray(nums, k));
    }
    public static int maxsubarray(int nums[], int k){
        HashMap<Integer,Integer> freqmap = new HashMap<>();
        int maxlength =0;
       int right = 0;
       int left = 0;
       while(right < nums.length)
       {
           //simply put in map check freq if first time get it 1 or add up +1
   freqmap.put(nums[right], freqmap.getOrDefault(nums[right], 0) + 1);

   while(freqmap.get(nums[right]) > k)//compare with freq of current window
   {
          freqmap.put(nums[left], freqmap.get(nums[left]) - 1);//if grtr simply shrink the freq 
          left++;
   }
      maxlength = Math.max(maxlength, right - left + 1);//maintain the lenght
      right++;
       }
       return maxlength;
       

    }
    
}
