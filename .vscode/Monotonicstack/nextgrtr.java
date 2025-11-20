//package .vscode.Monotonicstack;
import java.util.*;
public class nextgrtr { 
    public static void main(String args[]){
       int nums[] = {1,2,3,4,3};
       int  nextgrtrr []  = new int[nums.length];
      Stack<Integer> st  = new Stack<>();
      //
      for(int i = nums.length - 1; i >= 0; i--)
      {
           while(!st.isEmpty() && nums[st.peek()] <= nums[i])
           {
                st.pop();
           }
           if(st.isEmpty())
           {
             nextgrtrr[i] = -1;
           }else{
            nextgrtrr[i]  = nums[st.peek()];
           }
           st.push(i);
      }
           for(int i = 0; i< nextgrtrr.length; i++)
           {
               System.out.print(nextgrtrr[i] + " ");
           }

    }
    
    
}
