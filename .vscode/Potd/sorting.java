// package .vscode.Potd;

public class sorting {
    public static void main(String args[]){
        int nums[]  = {2, 7, 9, 5, 3};

         for(int i = 0; i < nums.length; i++)
         {
         for(int j  = i + 1; j < nums.length; j++)
         {
            if(nums[i] > nums[j])  
            {
             //swapp it
             int temp = nums[i];
             nums[i] = nums[j];
             nums[j] = temp;
            }
         }
         }    //the time complexity for this O(N^2)
            //space complexity there is no any extra space it will be O(N)

         for(int num : nums)
         {
           System.out.print(num + " ");
         }
    }
    
}
