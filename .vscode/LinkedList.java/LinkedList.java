//package .vscode.LinkedList.java;

class Node{
    int data;
    Node next;

    Node(int data, Node next){
         this.data = data;
         this.next = next;
    }
    Node(int data){
        this.data = data;
        this.next = null;
    }
};

public class LinkedList {
    public static void main(String[] args) {
        int arr[] = {4,6,8,3,2};
        //creating a new node with the value from array
        Node y = new Node(arr[3]);
        //printing the data from the aray
        System.out.println(y.data);
    }
   
    
}
