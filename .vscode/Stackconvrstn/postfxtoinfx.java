//package .vscode.Stackconvrstn;
import java.util.*;
public class postfxtoinfx {
    public static String convertposttoinfx(String s){
    //pop2() + current character + pop2()
        Stack<String> st = new Stack<>();
         
        for(int i = 0; i < s.length(); i++)
        {
           char c = s.charAt(i);
           //push the character or digit OR operad 
           if(Character.isLetterOrDigit(c) )
           {
               st.push(Character.toString(c));
           }else {
            //pop the top two stack charctrs
            String fp = st.pop();//first pop
            String sp = st.pop();//second pop

            //combine both with current charatr
            String ans = "(" + sp + c + fp + ")";
            st.push(ans);
           }  
        } 
       // return st.toString();
       return st.pop();
    }
    public static void main(String args[]){
      String s = "ab*c+";
      System.out.println("I am the infix: "+convertposttoinfx(s));
    } 
}
