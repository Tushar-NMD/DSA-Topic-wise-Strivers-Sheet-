//package .vscode.Hash.java;
import java.util.*;
//import java.util.LinkedHashMap.*;

public class lnkdhsmp {
    public static void main(String[] args) {
        //Use when if you want the key and value in same order
        LinkedHashMap<String, Integer> lhm = new LinkedHashMap<>();
        //TreeMap <String, Integer> tm = new TreeMap<>();
        lhm.put("India", 100);
        lhm.put("China",151);
        lhm.put("US",15);
 
       // System.out.println(lhm);
        
      //not maintain the same order
        HashMap<String, Integer> hm = new HashMap<>();
        hm.put("India", 100);
        hm.put("China",151);
        hm.put("US",15);
 
        System.out.println(hm);
        System.out.println(lhm);
 
    }
    
}
