//package .vscode.Stackconvrstn
import java.util.*;
public class infixtoprefix {
    private static int precedence(char ch){
            //mention the order
            if(ch == '^')
            {
              return 1;
            }else if(ch == '*' || ch == '/')
            {
               return 2;
            }else if(ch == '+' || ch == '-')
        {
           return 3;
        }else{
            return -1;
        }

    }
    //method for converting infix to postfix
    public static String infxtopostfx(String s){
      
        StringBuilder result = new StringBuilder();

        Stack<Character> st = new Stack<>();

        for(int i = 0; i < s.length(); i++)
        {
            char c = s.charAt(i);
           if(Character.isLetterOrDigit(c))
           {
               result.append(c);
           }else if(c == '(')
           {
              st.push(c);
           }else if(c == ')')
           {
             while(!st.isEmpty() && st.peek() != '(')
             {
                   result.append(st.pop());
             }
             st.pop();
           }else {
            while(!st.isEmpty() && precedence(st.peek()) >= precedence(c))
            {
                 result.append(st.pop());
            }
            st.push(c);
           }
          
        }
        while(!st.isEmpty())
        {
         result.append(st.pop());
        }
        return result.toString();
    }
    //reverse method 
    static String rev(String s){
        char arr[] = s.toCharArray();
        int i = 0, j = arr.length-1;
        while(i <= j)
        {
            char temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        return new String(arr);

    }
    //method for replacement
    static String replacement(String s){
       StringBuilder res = new StringBuilder();
       for(int i = 0; i < s.length(); i++)
       {
          char c = s.charAt(i);
            if(c == ')')
            {
              res.append('(');
            }else if(c == '(')
            {
                 res.append(')');
            }else{
                res.append(c);
            }
       }
       return res.toString();
    }

    static String infixtoprefix(String s){
        //step -1 reverse the expression
       String rev = rev(s);
       
       //step -2 replace the rev with ')' and '('
      String mid = replacement(rev);
      //step -3 convert in postfix replacement expression

      String postfix = infxtopostfx(mid);
      //step -4 reverse the postfix expression

      return rev(postfix);
    }
   
    public static void main(String args[]){
      String s = "(A+B)*c";
      System.out.println(infixtoprefix("I am the final prefix : " +s));
    }
}

