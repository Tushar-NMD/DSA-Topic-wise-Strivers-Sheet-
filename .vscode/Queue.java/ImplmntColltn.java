//package .vscode.Queue.java;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;

public class ImplmntColltn {
    public static void main(String[] args) {
        //if string integer || string anything construct accrdng to question
        //Queue<Integer> q = new LinkedList<>(); // ArrayDeque
        Queue <Integer> q = new ArrayDeque<>();
        q.add(1);
        q.add(2);
        q.add(3);

        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }
    }
    
}
