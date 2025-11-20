//package .vscode.Monotonicstack;
 import java.util.*;
public class largesthistogram {

   public static void nextsmlrl(int arr[]){
    int maxarea = 0;
    Stack<Integer> st = new Stack<>();
    int nextsl[] = new int[arr.length];
    int nextsr[] = new int[arr.length];
//step 1 : next samller element from left
    for(int i = 0; i < arr.length; i++)
    {
       while(!st.isEmpty() && arr[st.peek()] >= arr[i])
       {
          st.pop();
       }
        if(st.isEmpty())
        {
          nextsl[i] = -1;
        }else{
            nextsl[i] = st.peek();
        }
        st.push(i);
       }
    
    //step 2 : next smaller element from the right (revrese the loop)
    st = new Stack<>();//object
    for(int i = arr.length - 1; i>=0; i--)
    {
       while(!st.isEmpty() && arr[st.peek()] >= arr[i])
       {
          st.pop();
       }
        if(st.isEmpty())
        {
          nextsr[i] = arr.length;
        }else{
            nextsr[i] = st.peek();
        }
        st.push(i);
       }
       //step 3 : calculate the width with the use of height
    for(int i = 0; i < arr.length; i++)
    { 
        int height = arr[i];
        
        int width = nextsr[i] - nextsl[i] - 1;
        int currArea = height * width;
        maxarea = Math.max(maxarea, currArea);

    }
    System.out.println("highest rectangle : " + maxarea);
}
    public static void main(String args[]){
      int arr[] = {2,1,5,6,2,3};

      nextsmlrl(arr);
    }
    
}
