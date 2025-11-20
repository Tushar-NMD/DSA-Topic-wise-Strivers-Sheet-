//package .vscode.LinkedList.Stack;

public class agnusngarr {
    public static void main(String args[]){
        stack s = new stack();
        //these elmnt are simply at rest 
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        System.out.println("I am the pop element:"+s.pop());//it will go to the pop method and then work
        System.out.println("I am the top element:"+s.top());//its also work when method is called
        System.out.println("I am the total size:"+s.size());//same 
    }
    
}

   class stack{
    int size = 1000;//size of array 
    int top = -1;//set the pointer 
    int arr[] = new int[size];//create the size of the aray

    //push with argument x 
    void push(int x){
        top = top + 1;
        arr[top] = x;                                                                                                                                                       
    }
    //pop with an int return type  
    int pop(){
        int  x = arr[top];
        top = top - 1;
        return x;
    }
    //top 
    int top(){
        int x = arr[top];
        return arr[top];
    }
    //size of array
    int size(){
        top = top + 1;
        return top;
    }

   }
