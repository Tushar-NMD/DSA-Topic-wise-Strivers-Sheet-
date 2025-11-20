//package Arrays.java.Arr.java.JavaCollection.java.String.java;

import java.util.Stack;

public class validparnthessis {
    public static void main (String args[]){

        String s = "(())((";
        System.out.println("NO OF PARNTHSIS FOR BALANCEING : "+validprnthesis(s));

    }
    public static int validprnthesis(String s)
    {
        Stack <Character> st = new Stack<>();
       int count =0;
       for(int i=0; i<s.length(); i++)
       {
           if(s.charAt(i) == '(')
           {
             st.push(s.charAt(i));
           }else if(!st.empty())
           {
               st.pop();
           }else
           {
              count++;
           }
       }
       while(!st.empty())
       {
             count++;
             st.pop();
       }
       return count;
    }
    
}
