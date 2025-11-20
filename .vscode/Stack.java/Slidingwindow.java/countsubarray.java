//package .vscode.Stack.java.Slidingwindow.java;

public class countsubarray {
    public static void main (String args[]){
        // Hard problem of leetcode google , Amazon etc product based compay qs
      int nums[] = {2,1,4,3,5} , k = 10;

      long subarr = countsubarrayy(nums, k);
      System.out.println("Total number of subarray is  : "  +subarr);
    }

    public static long countsubarrayy(int nums[], int k){
         int left = 0;
         long window = 0;
         long ans = 0;
         for(int right = 0; right < nums.length; right++)
         {
            window = window + nums[right];
            while(window * (right - left + 1) >= k)
            {
                window = window - nums[left];
                left++;

            }
            ans = ans + (right - left + 1);
         }
         return ans;
    }
    
}
