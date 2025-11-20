//package .vscode.Stackconvrstn;
import java.util.*;

public class prefixtopostfix {
    public static String converfromprefixtopostfx(String s){
 
        Stack<String> st = new Stack<>();
        for(int i = s.length() -1; i >= 0; i--)
        {
           char c = s.charAt(i);
           if(Character.isLetterOrDigit(c))
           {
               st.push(Character.toString(c));
           }else{
            //pop()1 + pop()2 + oprtor
            String fp = st.pop();
            String sp = st.pop();
            String ans = fp + sp + c;

            st.push(ans);
           }

        }
           return st.pop();
    }
    public static void main(String args[]){
        String s = "/-AB*+DEF";
        System.out.println("I am the postfix Expression   :  "+ converfromprefixtopostfx(s));

    }
    
}
