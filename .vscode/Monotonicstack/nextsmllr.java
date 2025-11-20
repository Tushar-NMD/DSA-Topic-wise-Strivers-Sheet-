//package .vscode.Monotonicstack;
import java.util.*;
import java.util.Stack;
public class nextsmllr {
    public static void main(String[] args) {
        int A[] = {3,1,2,4};
        int  nextsmllr []  = new int [A.length];
        Stack<Integer> st = new Stack<>();
        for(int i = A.length -1; i >= 0; i--)
        {
           while(!st.isEmpty() && A[st.peek()] >= A[i])
           {
               st.pop();
           }
           //first condition when the stack is empty
           if(st.isEmpty())
           {
               nextsmllr[i] = -1;
           }else{
               nextsmllr[i] = A[st.peek()];
           }
           st.push(i);
        }
         for(int i = 0; i< nextsmllr.length; i++)
           {
               System.out.print(nextsmllr[i] + " ");
           }
       
    }
    
}
