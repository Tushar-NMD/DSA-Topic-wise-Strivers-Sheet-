import java.util.List;

public class ArrayList {

    public static void main(String[] args) {
       List<Integer> list = new java.util.ArrayList<>();
       //Add integet//

       list.add(100);
       list.add(4);
       list.add(78);
       //print//

       System.out.println(list);
       //Remove index element//

       list.remove(1);
       //print after removing//
       System.out.println(list);

       //Add element to the existing index//
       list.set(0,2);
       System.out.println(list);
    }
}