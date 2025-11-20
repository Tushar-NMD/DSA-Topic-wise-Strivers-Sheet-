//package .vscode.Stack.java.Slidingwindow.java;

public class subarrayprod {
    public static void main(String  args[]){
        int nums[] = {10,5,2,6}, k = 100;
        //find the product of subarray which product is less than the given k integer
         /*  int finalans = subarrayproduct(nums, k);
           System.out.println("Final subarray which are less than are  " +finalans);*/
           System.out.println(subarrayproduct(nums, k));

    }
    public static int subarrayproduct(int nums[] , int k){
        //Brute force solution
           /*  int ans =0;
          for(int i=0; i<nums.length; i++)
          {
             int product = nums[i];
             if(product < k)
             {
                  ans++;
             }
             for(int j =i +1; j<nums.length; j++)
             {
                 product = product * nums[j];
                 if(product < k)
                 {
                     ans++;
                 }else{
                    break;
                 }
             } 
          }
          return ans;*/
          //10 5 2 6
          //SLIDING WINDOW//
          if(k <= 1)
          {
             return 0;
          }
          int end = 0;
          int start =0;
          int prod = 1;
          int count =0;
          while(end < nums.length)
          {
                prod = prod * nums[end];
                while(prod >= k)
                {
                    //simply divide and srink and increamen the counter
                    prod = prod/nums[start];
                    start++;
                }
                count = count + (end - start + 1);
                end++;
          }
          return count;
          //TC O(2N)
    }
    
}
