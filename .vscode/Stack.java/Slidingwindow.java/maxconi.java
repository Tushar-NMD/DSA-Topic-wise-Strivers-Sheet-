//package .vscode.Stack.java.Slidingwindow.java;

public class maxconi {
    public static void main(String args[]){

        int nums [] = {1,1,0,1,1,1};
//maximum consicutive ones or before zero the maximum subarray which have maximum sum

       // System.out.println(findmaxconsicutive(nums));
       int res = findmaxconsicutive(nums);
       System.out.println("The result is  :  "+res);
    }
    public static int findmaxconsicutive(int nums[]){
            int window =0;
            int left =0;
            int n = nums.length;
            int ans =0;
            for(int right =0; right<n; right++)
            {
               window = window + nums[right]; //1 + 1 + 0 = 2

               while(right - left + 1!= window)
               {
                   window = window - nums[left];
                   left++;
               }
               ans = Math.max(ans, right - left + 1);
              // return ans ;
            }
            
            return ans;

            

    }
    
}
