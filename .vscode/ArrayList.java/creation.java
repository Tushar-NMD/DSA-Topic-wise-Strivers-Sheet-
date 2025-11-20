//package .vscode.ArrayList.java;
import java.util.*;
public class creation {
    public static void main(String[] args) {
        //Syntax to define Array list
        //Java Collection Frameworks
       // ClassName objectName = new ClassName();
        ArrayList<Integer> list= new ArrayList<>();
        ArrayList<String> list2= new ArrayList<>();
        ArrayList<Boolean> list3= new ArrayList<>();
        //add 
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        System.out.println(list);
        //Get operation -O(1)

       int elmnt= list.get(2);
       System.out.println(elmnt);

       //remove elemnt

       list.remove(2);
       System.out.println(list);


       //Set elment

       list.set(2, 10);
       System.out.println(list);

       //contain 
       //givinf val in bool if contains true else false

       System.out.println(list.contains(1));
       System.out.println(list.contains(11));

       //add elmnt at indx

       list.add(1,9);
       System.out.println(list);
       list.size();
       System.out.println(list.size());

       //print array list

       for(int i=0; i<list.size(); i++){
           System.out.print(list.get(i)+" ");

       }
       System.out.println();


    }
    
}
