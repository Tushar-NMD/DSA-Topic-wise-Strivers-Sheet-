//package .vscode.Stackconvrstn;
import java.util.*;
public class preficxtoinfx {
    public static String covrtprfxtoinfx(String s){
      //'(' + pop1() + current char + pop2()
       Stack<String> st = new Stack<>();
       for(int i = s.length() -1; i >= 0; i--)
       {
          char c = s.charAt(i);
          if(Character.isLetterOrDigit(c))
          {
             st.push(Character.toString(c));
          }else{
            String fp = st.pop();
            String sp = st.pop();
            String ans = '('+ fp + c + sp + ')';
            st.push(ans);
          }
       }
       return st.pop();
    }
    public static void main(String args[]) {
        String s = "+A*BC";
        System.out.println(covrtprfxtoinfx(s));
    }
    
}
