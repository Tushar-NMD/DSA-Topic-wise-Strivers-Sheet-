//package .vscode.Stack.java.Slidingwindow.java;

public class maxcons1iii {
    public static void main(String args[]){
        int nums[] = {1,1,1,0,0,0,1,1,1,1,0};
        int k =2;
        System.out.println("The max consicutive ones sum is :   "+max(nums, k));

      }
      public static int max(int nums[], int k){
        int window =0;
        int left =0;
        int ans =0;
        for(int right =0; right<nums.length; right++)
        {
     //add up all the elemnt in window 
             window =  window + nums[right];
 //condition is sum and k is less than current length then 
 //start removing from last to the window 
           while(window + k < right - left + 1)
           {
            window = window - nums[left];
            //increase the pointer left 
             left++;
           }
           //maintain the maximum
           ans = Math.max(ans , right - left +1);
        }
        return ans;
      }
    
}
