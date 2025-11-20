//package .vscode.LinkedList.Stack;
import java.util.*;
public class parnthsis {
    public  static  void main(String args[]){
        //your work is to check the paranthesis are balanced if yes return true not return false
      String s = "([{}])";
      System.out.println(checkforvalid(s));
    }

    public static boolean checkforvalid(String s){
        //create a empty stack 
        Stack<Character> st = new Stack<Character>();
       
        for(char c : s.toCharArray())
        {
           if(c == '(' || c == '[' || c == '{')
           {
               st.push(c);
           }else{
            if(st.isEmpty()) return false;
            char ch = st.pop();
            if(c == ')' && ch == '(' || c == ']' && ch == '[' || c == '}' && ch == '{')  continue;
            else{
                return false;
            }
           } 
        }
        boolean ans = false;
        if(st.isEmpty())
        {
             ans = true;
        }
        return ans;
           //return st.isEmpty();
    }
    
}
