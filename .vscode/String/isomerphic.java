//package .vscode.String;
import java.util.*;
public class isomerphic {
    public static boolean findisomerphic(String s, String t){
        HashMap<Character,Integer> fqmap = new HashMap<>();
        HashMap<Character,Integer> fqmap1 = new HashMap<>();
        int size1 = 0;
        int size2 = 0;

       if(s.length() != t.length())  return false;
       for(int i = 0; i < s.length(); i++)
       {
        char ch = s.charAt(i);
          fqmap.put(ch, fqmap.getOrDefault(ch , 0)  +1);
          size1 = fqmap.size();
       }
       
       for(int j = 0; j < t.length(); j++)
       {
        char c = t.charAt(j);
          fqmap1.put(c, fqmap1.getOrDefault(c , 0)  +1);
           
          size2 = fqmap1.size();
       }
     if(size1 != size2) return false;
     return true;
    }
    public static void main(String args[]){
       
     String s = "foo", t = "bar";
        System.out.print(findisomerphic(s, t));
    }
    
}
