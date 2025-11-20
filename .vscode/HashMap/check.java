import java.util.*;
public class check {
    public static void main(String args[]){
        HashMap<Integer, Integer> map = new HashMap<>();
         int arr[] = {1,1,2};

       for(int num : arr)
       {
       map.put(num, map.getOrDefault(num, 0) + 1);
       }
       System.out.print(map);
    }
    
}
