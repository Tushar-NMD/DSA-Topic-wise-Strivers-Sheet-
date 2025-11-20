//package .vscode.LinkedList.java;
class Node{
    int data;
    Node next;

    Node(int data, Node next)
    {
       this.data= data;
       this.next= next;
    }
    Node(int data)
    {
      this.data = data;
      this.next= null;
    }
};
public class TraverseLL {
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
    private static int lengthll(Node head){
        int cnt=0;
        Node temp = head;
        while (temp!=null) 
        {
            temp = temp.next;
            cnt++;
        }
        return cnt;//Length of Linked List//
    }
    private static Node removehll(Node head){
        if(head==null) return null;
        Node temp= head;
        return head;
    
    }
    public static void main(String[] args) {
        int arr[] = {10,23,56,8};
      Node head=  convertarrll(arr);
      /*Node temp = head;
      while (temp!=null) {
        System.out.print(temp.data + " ");
        temp = temp.next;*/
        //System.out.println(lengthll(head)); 
      head = removehll(head);
      System.out.print(head.data);
    }
    
}
