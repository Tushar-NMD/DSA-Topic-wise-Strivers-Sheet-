//package .vscode.Monotonicstack;
import java.util.*;
import java.util.Stack;
public class asterioidcoll {
    public static void main(String args[]){
       int arr[] = {4,7,1,1,2,3,-3,-7,17,15,-1,-16};
       Stack <Integer> stk = new Stack<>();
       //1 if positive elemnt push in the stack
          Stack<Integer> st = new Stack<>();
         //1 push the positive 
         for(int i : arr)
         {
            if(i > 0)
            {
               stk.push(i);
               //2 when negative pop untill collision not normal
            }else{
                while(!stk.isEmpty() && Math.abs(i) > stk.peek() && stk.peek() > 0)
                {
                  stk.pop();
                }
                //3 two negative push 
                if(stk.isEmpty() || stk.peek() < 0)
                {
                  stk.push(i);
                  // 4 when they are same 
                }else if(i + stk.peek() == 0)
                {
                   stk.pop();
                }
            }

         }
         //final for store the result from the stack
         int res[] = new int[stk.size()];
         for(int i = res.length -1; i >= 0; i--)
         {
              res[i] = stk.pop();//fill oppsite in the result
         }
         for(int i = 0; i < res.length; i++)
         {
             System.out.print(res[i] + " ");
         }

    }
    
}
