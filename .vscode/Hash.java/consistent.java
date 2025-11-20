//package .vscode.Hash.java;
import java.util.*;
import java.util.HashSet;

public class consistent {
    public static void main(String args[]){
        String allowed = "ab";
        //there is no need of order it can be in any orderz
        String words [] = {"ad","bd","aab","ab","abb","ba"};

        System.out.println("Number of consistent in the words are = " +countconsistent(allowed, words));
    }
        public static int countconsistent(String allowed, String[] words){
            int consistent = 0;
//add all the character into the set 
        HashSet <Character> set = new HashSet<>();

        for(int i=0; i<allowed.length(); i++)
        {
           set.add(allowed.charAt(i));
        }
 //iterate in the words
        for(String ch : words)
        {
     //intialize a true flag
            boolean flag = true;
    //iterate with ch
           for(int i=0; i<ch.length(); i++)
           {
            //check each character of i contains in set or not
              if(!set.contains(ch.charAt(i)))
              {
                //if not simply false
                 flag = false;
              }
//come out from ch and check if flag is true then increment cnstn
           }
           if(flag == true)
           {
              consistent++;
           }
        }
        //At the end of the day simply rturn the consistenet
        return consistent;
        }
        
    
    
}
