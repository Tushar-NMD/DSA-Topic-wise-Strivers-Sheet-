//package .vscode.String;
import java.util.*;
public class substringwithkdis {
 public static int countSubstr(String s, int k) 
    {
      
        return findthesubstring(s , k) - findthesubstring(s, k - 1);
     }
    public static int findthesubstring(String s, int k){
        //sliding window
        HashMap <Character, Integer> fq = new HashMap<>();
        int left = 0;
        int right = 0;
        int count = 0;
        while(right < s.length())
        {
            char rightchar = s.charAt(right);
           fq.put(rightchar, fq.getOrDefault(rightchar, 0) +1);
             
           //hashmap size not frequncy
           while(fq.size() > k)
           {
              char leftchar = s.charAt(left);
              fq.put(leftchar, fq.get(leftchar) - 1);
              //remove the character which have 0 frequency
              if(fq.get(leftchar) == 0)
              {
                 fq.remove(leftchar);
              }
              //expand the window size
              left++;
           }
           //overall pointer and current count 
           count = count + (right - left + 1);
           
           right++;
        }
            return count;
    }
    public static void main(String args[]){
        String s = "aba";
        int k = 2;
        System.out.print("I am the substring : "+countSubstr(s, k));
    } 
}
