//package .vscode.LinkedList.java;
class Node{
    int data;
    Node next;

    Node(int data, Node next)
    {
      this.data= data;
      this.next= next;
    }
    Node(int data){
      this.data= data;
      this .next= null;
    }
};

public class Array2LL {
    private static Node convertarrll(int[] arr){
        Node head = new Node(arr[0]);
        Node mover = head;
        for(int i=1; i<arr.length; i++)
        {
          Node temp = new Node(arr[i]);
          mover.next = temp;
          mover = temp;
        }
        return head;
    }
    public static void main(String[] args) {
        int arr[] = {10,23,56,8};
      Node head=  convertarrll(arr);
      System.out.println(head.data);
    }
    
}
