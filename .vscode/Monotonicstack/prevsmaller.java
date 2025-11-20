//package .vscode.Monotonicstack;
import java.util.*;
public class prevsmaller {

    public static void main(String args[]){
        Stack<Integer> st = new Stack<>();
        int arr[] = {3,1,2,4};
        
        int prevsmlr[] = new int[arr.length];
        for(int i = 0; i < arr.length; i++)
        {
          //condtn 1
          while(!st.isEmpty() && arr[st.peek()] >= arr[i])
          {
              st.pop();
          }
          if(st.isEmpty())
          {
             prevsmlr[i] = -1;
          }else{
            prevsmlr[i] =  arr[st.peek()];
          }
          st.push(i);
        }
              for(int i = 0 ; i < prevsmlr.length; i++)
              {
                   System.out.print(prevsmlr[i] + " ");
              }
    }
    
}
