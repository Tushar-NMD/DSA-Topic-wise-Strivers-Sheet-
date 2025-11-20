import java.util.*;
public class Hashmap {

   public static void main(String[] args) {
      //create Empty Hashset 
      HashMap<String, Integer> hm = new HashMap<>();
      
      //Insert -O(1)
      hm.put("India", 100);
      hm.put("China", 150);
      hm.put("US", 50);
      //it can be unoeder

      System.out.println(hm);

      //get the value

     /*int population = hm.get("India");
     System.out.println(population);

     System.out.println(hm.get("Indonesia"));

     //contains key

     System.out.println(hm.containsKey("India"));//true
     System.out.println(hm.containsKey("Indonesia"));//false*/

     //remove - O(1)
      System.out.println(hm.remove("China"));
      System.out.println(hm.remove("Idonesia"));
        System.out.println(hm);

        //TO get the size of the hashet 

        System.out.println(hm.size());

        //Is Empty

        System.out.println(hm.isEmpty());

        //CLEAR 
        //Clear the all existig output
        hm.clear();
        System.out.println(hm.isEmpty());
   }
}