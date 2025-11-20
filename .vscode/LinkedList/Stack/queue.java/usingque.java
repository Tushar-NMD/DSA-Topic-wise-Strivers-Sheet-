import java.util.*;
public class usingque {
   public static void main(String args[]){
    Stack s = new Stack();
    s.push(1);
    s.push(2);
    s.push(3);
    s.push(4);
      System.out.println("I am the poped elmnt : "+ s.pop());
     System.out.println("I am the size of the stack : "+s.size());
     System.out.println("I am the peek of the stack : "+s.peek());
   }
}
   class Stack{
    Queue <Integer> q = new LinkedList<>();//create throught the LL
    //opretaion : push 1 , push 2 ,push 3, pop(), 
    //push operation using queue//
    void push(int x){
        if(q.size() == 0) 
        {
        q.add(x);//x is the data provided by the oprtn
        }else{
            q.add(x);
            for(int i = 0; i<q.size() - 1; i++)
            {
               q.add(q.remove());
            }
        }
    }
    int pop(){
       return q.remove();
    }
    int size(){
        return q.size();
    }
     int peek(){
        return q.peek();
     }
}




    
