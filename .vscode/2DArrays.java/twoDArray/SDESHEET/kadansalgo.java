//package .vscode.2DArrays.java.twoDArray.SDESHEET;

public class kadansalgo {
    public static void main (String args[])
    {
       int nums [] = {-2,-1,-3};
       //{-2,1,-3,4,-1,2,1,-5,4};
       //your work is to find the maximum sum of subarray
       //KADAN'S ALGORITHM

       System.out.println("Maximum sum is : "+ subarraysum(nums));
    }

    public static int subarraysum(int nums[]){
        int maxsum = nums[0];
        int sum = 0;
 
        for(int i=0; i<nums.length; i++)
        {
          sum = sum + nums[i];
          //maxsum calculated
          
          maxsum = Math.max(sum,maxsum);
          //if the sum is negative only set sum is to zero
          if(sum < 0)
          {
            sum =0;
          }
        } 
        return maxsum;//at the end of the day simply return the return the max sum

    }
    
}
