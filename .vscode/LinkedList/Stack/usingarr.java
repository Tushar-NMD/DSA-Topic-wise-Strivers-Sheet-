//package .vscode.LinkedList.Stack;

  public class usingarr {
    public static void main(String args[]){
    stack s = new stack();
    s.push(1);
    s.push(2);
    s.push(3);
    s.push(4);
    
    System.out.println(s.pop());

     s.push(5);
     System.out.println(s.pop());
    }
    
}
  class stack{
    int size = 1000;
    int arr[] = new int[size];
     int top = -1;

      //push
     void push(int x){
       top++;
      arr[top] = x;
     }
     //pop
     int pop(){
         int x = arr[top];
         top--;
         return x;
     }

  }