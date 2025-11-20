//package .vscode.Stack.java;
import java.util.ArrayList;

public class Impletation {
    static class Stack{
        static ArrayList<Integer> list = new ArrayList<>();
         //is Empty
         
        public static boolean isEmpty(){
            return list.size() == 0;
        }
     //push - add top element to the stack

        public static void push(int data){
            list.add(data);
    }
    //pop - remove the top elemnt to the stack
    public static int pop(){
        if (isEmpty()) {
            return -1;
        }
        int top = list.get(list.size() - 1);
        list.remove(list.size() - 1);
        return top;
    }

    //peak
    public static int peek(){
        if (isEmpty()) {
            return -1;
        }
        return list.get(list.size() - 1);
        
    }
    }
    public static void main(String[] args) {

        Stack s = new Stack();

        s.push(1);
        s.push(2);
        s.push(3);

        while (!s.isEmpty()) 
        {
            System.out.println(s.peek());
            s.pop();
            
        }
        
    }
    
}
