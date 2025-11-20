//package .vscode.LinkedList.DoublyLL;

public class DoubleLL {
    public class Node{
        int data;
        Node next;
        Node prev;

        public Node(int data){
            this.data = data;
            this.next = null;
            this.prev = null;

        }
    }
    public static Node head;
    public static Node tail;
    public static int size;

    //add
      public void addFirst(int data){
        Node newNode = new Node(data);
          size++;
            if(head == null)
            {
               head = tail = newNode;
               return;
            }

            newNode.next = head;//link to newNode
            head.prev = newNode;//link prev to newNode
            head = newNode;//head to be newNode
      }
      public void print(){
        Node temp = head;
        while(temp != null)
        {
          System.out.print(temp.data + "<->");
          temp = temp.next;
        }
        System.out.println("null");
      }

    //remove
    public int removeFirst(){
        if(head == null)
        {
        System.out.println("DLL id empty");
        return Integer.MIN_VALUE;
        }
         
        if(size == 1)
        {
          int val = head.data;
          head = tail = null;
          size--;
          return val;
        }
        int val = head.data;
        head = head.next;
        head.prev = null;
        size--;
        return val;
    }

    public void  printreverse(){
      Node curr = head;
      Node prev = null;
      Node next;

      while(curr != null)
      {
          next = curr.next;
          curr.next = curr.prev;
          curr.prev = curr.next;
          prev = curr;
          curr = next;
      }
     head = prev;

    }
    public static boolean checkforloop(){
      Node fast = head;
      Node slow = head;
       
      while(fast != null && fast.next != null)
      {
          fast = fast.next.next;
          slow = slow.next;
          if(slow == fast)
          {
            return true;
          }
      }
      return false;
    }

   
    public static void main(String args[]){
      DoubleLL dll = new DoubleLL();
      dll.addFirst(5);
      dll.addFirst(4);
      dll.addFirst(3);
      dll.addFirst(2);
      dll.addFirst(1);

     // dll.print();
      System.out.println("Size of DLL: "+size);
     // dll.removeFirst();
      //dll.print();
     // System.out.println(dll.size);
     dll.print();
     dll.printreverse();
     dll.print();
     
    }
    
}
