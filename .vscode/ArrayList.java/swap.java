//package .vscode.ArrayList.java;
import java.util.*;

public class swap {
    public static void main(String[] args) {
        
        int idx1 = 1, idx2=2;
        ArrayList<Integer> list = new ArrayList<>();

        list.add(4);
        list.add(5);
        list.add(7);
        list.add(50);
        //int idx1 = 1, idx2=3;
        System.out.println(list);
        swap(list, idx1, idx2);
        System.out.println(list);

    
    } 
    public static void swap(ArrayList<Integer> list, int idx1 , int idx2){
        int temp = list.get(idx1);
        list.set(idx1, list.get(idx2));
        list.set(idx2, temp);

    }
    
}
