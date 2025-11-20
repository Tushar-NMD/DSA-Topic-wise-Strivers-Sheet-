//package .vscode.Stack.java.Slidingwindow.java;

public class maxconsicuitveones {
    public static void main (String args[]){
        int nums [] = {1,1,0,1,1,1};
        //your work is to find the maximum one length in the given nums
      System.out.println("Maximum length of continious one is : "  +  maxconsicutiveoness(nums));

    }
    public static int maxconsicutiveoness(int nums[]){
        int window = 0;
        int res = 0;
        int left = 0;
       for(int right = 0; right < nums.length; right++)
       {
          window = window + nums[right];

          while(right - left + 1!= window)
          {
              window = window - nums[left];
              left++;
          }
          res = Math.max(right - left + 1, res);
       }
        return res;

    }
    
}
