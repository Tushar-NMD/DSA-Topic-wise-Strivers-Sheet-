//package .vscode.LinkedList;
import java.util.LinkedList;

public class framework {
    public static void main(String args[]){
      //create - object int ,double etc
      LinkedList<Integer> ll = new LinkedList<>();
      
      //add
      ll.addLast(1);
      ll.addLast(2);
      ll.addFirst(0);
      //0->1->2->null
      System.out.println(ll);

      //remove
      ll.removeFirst();
      System.out.println(ll);
    }
    
}
