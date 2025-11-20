//package .vscode.Monotonicstack;
import java.util.*;
import java.util.Stack;
public class removekdigit {
    public static String deletekdigit(String s , int k){
       Stack<Character> stack = new Stack<>();
        //edge case 
        if(s.length() == k)
        {
          return "0";
        }
        //int i =0;
        //while(i<s.length())
        for(int i = 0; i < s.length(); i++){
            //whenever meet a digit which is less than the previous digit, discard the previous one
            while(k >0  && !stack.isEmpty() && stack.peek()>s.charAt(i)){
                stack.pop();
                k--;
            }
            stack.push(s.charAt(i));
            //i++;
        }
        
        // corner case like "1111"
        while(k>0){
            stack.pop();
            k--;            
        }
        
        //construct the number from the stack
        StringBuilder sb = new StringBuilder();
        while(!stack.isEmpty())
        {
            sb.append(stack.peek());
            stack.pop();
        }
        sb.reverse();

        
        //remove all the 0 at the head
        while(sb.length()>1 && sb.charAt(0)=='0')
        {
            sb.deleteCharAt(0);
       
        }
        return sb.toString();
    }
    public static void main(String args[]){
      String s = "1432219";
      int k = 3;
      System.out.println(deletekdigit(s, k));
    }
    
}
