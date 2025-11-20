//package .vscode.Stack.java.Slidingwindow.java;
import java.util.*;
public class kunique {
    public static void main (String args[]){

        String s = "aaabbccd";
        int k = 2;
//your workk is to find the k unique longest substring in given string
     System.out.println( "Max substring in String is :"  + maxuniquestring(s, k));
    }

    public static int maxuniquestring(String s, int k){
    HashMap <Character, Integer> fhmp = new HashMap<>();
    int right = 0;
    int left = 0;
    int maxlen = 0;
    int ans = 0;

    while(right < s.length())
    {
          //expanding the window untill its not become the invalid 
          //it is done by the mapsize
      fhmp.put(s.charAt(right),fhmp.getOrDefault(s.charAt(right),0) + 1);

      while(fhmp.size() > k)//once its invalid
      { 
         //shrink the window from left
          fhmp.put(s.charAt(left), fhmp.get(s.charAt(left)) - 1);
          //once a left window freqency become zero simply remove it
          if(fhmp.get(s.charAt(left)) == 0)
          {
            fhmp.remove(s.charAt(left));
          }
          left++;
      }
        ans = Math.max(ans, right - left + 1);//maintain the valid string length
        right++;
    }

    return ans;
    }
    
}
