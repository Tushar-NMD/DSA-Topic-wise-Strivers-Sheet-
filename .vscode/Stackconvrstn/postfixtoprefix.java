//package .vscode.Stackconvrstn;
import java.util.*;
public class postfixtoprefix {
    public static String convertpstfxtoprefx(String s){
        //current char + pop2() + pop1()
        Stack<String> st = new Stack<>();
         for(int i = 0; i < s.length(); i++)
         {
            char c = s.charAt(i);
            if(Character.isLetterOrDigit(c))
            {
             st.push(Character.toString(c));
            }else{
                //pop the first two elmnt from the stack
                String fp = st.pop();
                String sp = st.pop();
                String ans = c + sp + fp;
                st.push(ans);
            }
         }
        // return st.toString();
        return st.pop();

    }
    public static void main(String args[]){
         String s = "AB-DE+F*/";
         System.out.println(convertpstfxtoprefx(s));
    }
    
}
