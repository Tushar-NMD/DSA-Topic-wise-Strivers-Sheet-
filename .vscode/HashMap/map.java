//package .vscode.HashMap;
import java.util.*;
public class map {
    public static int findthelongestlength(String s){
       HashMap<Character, Integer> map = new HashMap<>();
       int maxLen=0;
        //keep track of left pointer
        int left=0;

        //iterate from right pointer
        for(int right=0; right<s.length(); right++){
            //keep track of current character
            char c= s.charAt(right);
            //store the frequency count of current character
            map.put(c, map.getOrDefault(c, 0)+1);
            //if current char frequency is > than 2 then shrink window by incrementing left
            while(map.get(c)>2){
                char leftChar= s.charAt(left);
                //reduce the left freq count and keep shrinking until loop exists
                map.put(leftChar,map.get(leftChar)-1);
                left++;
            }
            //keep track of max len
            maxLen= Math.max(maxLen,right-left+1);
        }
        return maxLen;
    }
    public static void main(String args[]){
        String s = "bcbbbcba";
        //find the longest length that have at least two occurance of each word
        System.out.println(findthelongestlength(s));

    }
    
}
