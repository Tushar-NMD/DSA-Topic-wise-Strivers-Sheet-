//package .vscode.ArrayList.java;
import java.util.*;

public class SortList {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        list.add(50);
        list.add(45);
        list.add(12);
        list.add(48);

        System.out.println(list);
        Collections.sort(list);
        System.out.println(list);
    }
    
}
