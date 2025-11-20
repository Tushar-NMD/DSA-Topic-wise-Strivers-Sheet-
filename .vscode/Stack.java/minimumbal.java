//package .vscode.Stack.java;

import java.util.*;

public class minimumbal {
    public static void main(String[] args) {
        //minimum no of swap with paranthesis to make the string balanced 
        
        String s = "]]][[[";

        System.out.println("requred swap is : =" +balanceparths(s));
    }
    public static int balanceparths(String s){
        Stack <Character> st = new Stack<>();

         int mistchmatch = 0;
         for(int i=0; i<s.length(); i++)
         {
           if(s.charAt(i) == '[')
           {
               st.push(s.charAt(i));
           }else if(!st.empty())
           {
                st.pop();
           }else
           {
              mistchmatch++;
           }
         }
         return (mistchmatch + 1)/2;

    }
    
}
