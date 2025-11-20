//package .vscode.HashMap;
import java.util.*;
public class singleno {
    public static int findsingleno(int nums[]){
        HashMap<Integer, Integer> fmp = new HashMap<>();
        for(int num : nums)
        {
          fmp.put(num, fmp.getOrDefault(num, 0) + 1);

        }
        for(int m : nums)
        {
          if(fmp.get(m) == 1)
          {
             return m; 
        }
    }
      return -1;
}
    public static void main(String args[]){
      
        int nums[] = {5, 1, 1, 2, 2};
        System.out.print("I am the single no: " + findsingleno(nums));
       
    }
    
}
