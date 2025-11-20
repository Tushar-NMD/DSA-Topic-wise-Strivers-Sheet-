import java.util.*;
public class Vowelgame {
    public static boolean vowelkagame(String s){

        HashSet<Character> set = new HashSet<>(Arrays.asList('a','e','i','o','u'));
        for(int i = 0; i < s.length(); i++)
        {
          if(set.contains(s.charAt(i)))
          {
             return true;
          }
        }
        return false;

    }

    public static void main(String args[]){
        String s = "leetcoder";

        System.out.println(vowelkagame(s));

    }
}