//package .vscode.Stackconvrstn;
import java.util.*;
public  class infixtopostfx {
 private static int precedence(char ch){
        if(ch == '^')
        {
           return 3;
        }
       else if(ch == '*' || ch == '/')
        {
            return 2;
        }
        if(ch == '+' || ch == '-')
        {
            return 1;
        }
      
        return -1;
       
    }
   
    public static String infixtopostfix(String s){
        StringBuilder ans = new StringBuilder();
       
        Stack<Character> st = new Stack<>();
        for(int i = 0; i < s.length(); i++)
        {
            char c = s.charAt(i);
             
            if(Character.isLetterOrDigit(c))
            {
              ans.append(c);
              
            }else if(c == '(')
            { 
               st.push(c);
            }else if(c == ')')
            {
               while(!st.isEmpty() && st.peek() != '(')
               {
                   ans.append(st.pop());
                  
               }
               st.pop();//to remove the '('
            }else{
                while(!st.isEmpty() && precedence(st.peek()) >= precedence(c))
                {
                    ans.append(st.pop());
                   
                }
                st.push(c);
            }  
        }
        while(!st.isEmpty())
        {
            ans.append(st.pop());
            
        }
        return ans.toString();
    }
    public static void main(String args[]){
        String s = "a+b*(c^d-e)^(f+g*h)-i";
        System.out.println("I am conversion from infx TO postfx :" +infixtopostfix(s));
    }
    
}
