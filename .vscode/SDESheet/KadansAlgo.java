//package .vscode.SDESheet;

public class KadansAlgo {
    public static int findsubarraylargestsum(int nums[]){

        int max = nums[0];
        int sum = 0;
        for(int i = 0; i < nums.length; i++)
        {
          sum = sum + nums[i];

          //take care of negative 
          if(sum < 0)
          {
            sum = 0;
          }

          max = Math.max(sum, max);
        }
        return max;
    }
    public static void main(String args[]){
        int nums[] = {5,4,-1,7,8};
        System.out.println(findsubarraylargestsum(nums));
    }
    
}
