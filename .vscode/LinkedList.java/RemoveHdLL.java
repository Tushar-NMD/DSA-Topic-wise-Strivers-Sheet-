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
     this.data= data;
     this.next= null;
    }
};
private static Node convertarrll(int[] arr){
    Node head = new Node(arr[0]);//head on arr[0] ll
    Node mover = head;//pointer on head of ll
    for(int i=1; i<arr.length; i++)//1<4
    {
      Node temp = new Node(arr[i]);//take a temp pointer arr[1]
      mover.next = temp;//take another pointer at temp mover.next
      mover = temp;//take a pointer at temp name is mover
    }
    return head;
}
private static Node removehll(Node head){
    if(head==null) return null;
    Node temp= head;
    return head;

}
public class RemoveHdLL {
    public static void main(String[] args) {
        int arr[] = {4,8,9,3};
        Node head = removehll(head);
        System.out.print(head);
    }
    
}
