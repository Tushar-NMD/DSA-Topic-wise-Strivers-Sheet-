//package .vscode.2DArrays.java.twoDArray.SDESHEET;

public class invrstn {
    public static void main(String args[]){
        int nums[] = {5, 3, 2, 4, 1};
        System.out.println("Total no of invesion is :" + countinvrstn(nums));

    }
    public static int countinvrstn(int nums[]){
        int count = 0;
        for(int i = 0; i<nums.length; i++)
        {
          for(int j = i + 1; j<nums.length; j++)
          {
            if(nums[i] > nums[j])
            {
               count++;
            }
          }
        }
        return count;

    }
    
}
