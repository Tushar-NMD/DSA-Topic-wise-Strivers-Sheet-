//package .vscode.Stack.java;
import java.util.*;
public class mainfolder {
    public static void main (String args[]){
        //count the depth to back in main folder
        // condition one "/" move to the next child foldet
        //condition two "./" reamin at the same position
        //condition three "../" move to the back folder
        String logs[] = {"../","../","d1/","./"};
        //{"d1/","d2/","../","d21/","./"};
         //foldermain(logs);
          //System.out.println("The final folder after the declaration is  "   +foldermain(logs));
          int c=  foldermain(logs);
          System.out.println(c);

    }

    public static int foldermain(String [] logs) {
           /*  int folder =0;
            for(String log : logs)
            {
               if(log == "../")
               {
                  folder--;
               }else if(log == "./")
               {
                      continue;
               }else
               {
                  folder++;
               }
            }
            return folder;*/

            Stack <String> st = new Stack<String>();
            for(String log : logs)
            {
                 if(log == "../")
                 {
                    if(!st.empty())
                    {
                        st.pop();
                    }
                 }else if(log!= "./")
                 {
                    st.push(log);
                 }
            }
            return st.size();

    }
    
}
