//package .vscode.ArrayList.java;
import java.util.*;
public class MultiDiamension {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> mainlist = new ArrayList<>();

        ArrayList<Integer> list = new ArrayList<>();
        list.add(4); list.add(5);
        mainlist.add(list);

        ArrayList <Integer> list2= new ArrayList<>();
        list.add(6); list.add(3);

        mainlist.add(list2);

        for(int i=0; i<mainlist.size(); i++){
            ArrayList<Integer> currList = mainlist.get(i);

            for(int j=0; j<currList.size(); j++){
                System.out.print(currList.get(j)+ " ");


            }

            System.out.println();
            System.out.println(mainlist);


        }
        
    }
    
}
