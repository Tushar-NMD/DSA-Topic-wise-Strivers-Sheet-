//package .vscode.Stack.java;
import java.util.*;
public class StackDevta {
    public static void main(String[] args) {
        //Devta ji for everything leetcode ya kahi bhi 
        //create an empty stack
        Stack <Integer> s = new Stack<>();
        //push in stack
        s.push(1);
        s.push(2);
        s.push(3);
       //check if stack is empty
        while (!s.isEmpty()) {
            //return the top element withought removing it
            System.out.println(s.peek());
            //remove the element from the stack
            s.pop();
        }
    }
    
}
