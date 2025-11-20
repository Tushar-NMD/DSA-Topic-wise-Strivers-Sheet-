//package .vscode.Stack.java.Slidingwindow.java;

public class maximpoints {
    public static void main(String args[]){
       int nums[] = {1,2,3,4,5,6,1}, k = 3;
       
       System.out.println("Max Sum is    : "  + maxsum(nums, k));
    }
    public static int maxsum(int nums[] , int k){
        int window = 0;
          int rsum = 0;
          int sum = 0;
        for(int right = 0; right<k; right++)
        {
          window = window + nums[right];//Expanded window OR calulated the first k sum from start

        }
       int maxsum = window;
    
        for(int right = 0; right < k; right++)
        {
          window = window - nums[k - right - 1];//shrinking the window from left or starting
          rsum = rsum + nums[nums.length - 1 - right];//expanding from right or end  
          sum = window + rsum;
            if(sum > maxsum)
            {
              maxsum = sum;
            }
        }
        return maxsum;

    }
    
}
