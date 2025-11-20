//package .vscode.Stack.java.Slidingwindow.java;

public class nicesubarr {
    public static void main(String args[]){
        int nums[] = {2,2,2,1,2,2,1,2,2,2}, k = 2;
//your work is to find the no of odd no of subarry which is equall to the k
           System.out.println("Total subarray which is odd sub :" +  oddsubarray(nums, k));
    }
    public static int oddsubarray(int nums[], int k){
        int right =0;
        int left = 0;
        int max = 0;
        int temp =0;
        int count =0;

        while(right < nums.length)
        {
           if(nums[right] % 2 == 1)
           {
            count++;
             temp = 0;
           }
           while(count == k)
           {
              temp++;
              if(nums[left] % 2 == 1)
              {
                  count--;
              }
              left++;
              
           }
           max = max + temp;
           right++;
        }
        return max;

    }
    
}
