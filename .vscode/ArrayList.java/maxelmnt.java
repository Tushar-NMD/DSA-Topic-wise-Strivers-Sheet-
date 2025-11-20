//package .vscode.ArrayList.java;
import java.util.*;

public class maxelmnt {
    
    public static void main(String[] args) {

        int max = -1;
        ArrayList<Integer> list = new ArrayList<>();

        list.add(9);
        list.add(10);
        list.add(45);
        list.add(0);

        for(int i=0 ; i<list.size(); i++){
            if (max < list.get(i)) 
            {
                max= list.get(i);
            }

        }
       System.out.println("Max elmnt is:"+max);
    }
}
