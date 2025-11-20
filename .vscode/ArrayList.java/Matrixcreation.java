//package .vscode.ArrayList.java;
import java.util.*;
public class Matrixcreation {
    public static void main(String[] args) {
        //1 2 3 4
        //2 4 6 8
        //3 6 9 12
        ArrayList<ArrayList<Integer>> mainlist = new ArrayList<>();
        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        ArrayList<Integer> list3 = new ArrayList<>();
        ArrayList<Integer> list4 = new ArrayList<>();

        for (int i = 1; i < 5; i++) 
        {
            list1.add(i*1);
            list2.add(i*2);
            list3.add(i*3);
            
        }
        mainlist.add(list1);
        mainlist.add(list2);
        mainlist.add(list3);
        mainlist.add(list4);

        System.out.println(mainlist);

        //nested loops
        for(int i=0; i<mainlist.size(); i++){
            ArrayList<Integer> currList = mainlist.get(i);

            for(int j=0; j<currList.size(); j++){
                System.out.print(currList.get(j) +" ");

            }
            System.out.println();

        }

    }
    
}
