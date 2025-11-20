//package .vscode.Stack.java.Slidingwindow.java;

public class binarysumsubarr {
    public static void main (String args[]){
        int num []  = {1,0,1,0,1} , goal = 2;
//your work is to find the subarr which sum is equall to the goal

     System.out.println( "Total no of subarray "  + subarrsum(num, goal));

    }
    public static int subarrsum(int nums[], int goal){
        int max = 0;
        int window = 0;
        int left = 0;
        int right = 0;
        int temp = 0;

        while(right < nums.length)
        {
           window = window + nums[right];
           if(nums[right] == 1)
           {
              temp = 0;
           }
           if(window > goal)
           {
              window = window - nums[left];
              left++;
           }
           while(window == goal && left <= right)
           {
               temp++;
               window = window - nums[left];
               left++;

           } 
           max = max + temp;
           right++;
        }
        return max;

    }
    
}
