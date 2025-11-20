//package Arrays.java.Leetcodemedium.java;
//META INTERVIEW QUESTION
import java.util.*;
public class laragestandlowest {
    public static void main(String args[]){
        //minimum difference between the largest and smallest number
        
        int nums [] = {1,2,3,4,5,6,7,8,9};//{1,2,3};
        ///{1,5,0,10,14};
        System.out.println(largest(nums));
        

    }
    public static int largest(int nums[]){
        if(nums.length <= 3)
        {
            return 0;
        }
          int n = nums.length;
          Arrays.sort(nums);
          int res = Integer.MAX_VALUE;
           
          res = Math.min(res, nums[n - 4] - nums[0]);
          res = Math.min(res, nums[n - 3] - nums[1]);
          res = Math.min(res, nums[n - 2] - nums[2]);
          res = Math.min(res, nums[n - 1] - nums[1]);
          
          return res;
    }
    
}
