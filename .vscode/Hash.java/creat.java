//package .vscode.Hash.java;
import java.util.HashSet;
import java.util.Iterator;

public class creat {
    public static void main(String[] args){
       //creation
       HashSet<Integer> set = new HashSet<>();
       //Insert
       set.add(1);
       set.add(2);
       set.add(1);
       set.add(10);


       //Size

       System.out.println("size of set is:"+ set.size());
       //Print all elements
       System.out.println(set);
       //Search - contain


       if (set.contains(1)) {
        System.out.println("contain 1");
       }
       if (!set.contains(6)) {
        System.out.println("not contain");
       }

       //Delete

       set.remove(1);
       if (!set.contains(1)) {
        System.out.println("does not contain - we deleted it");
       }

       //Iterator
       Iterator it = set.iterator();
       //hashNext
       while(it.hasNext()){
           System.out.println(it.next());
       }

    }   
}
