//package .vscode.LinkedList;

public class create {//simple class for NODE
    
    public static class Node{//for constructor object is intialized
        int data;
        Node next;

        public Node(int data){//constructor
            this.data = data;
            this.next = null;

        }
    }
    public static Node head;//haid of linkedlist
    public static Node tail;//tail of linkedlist
    public static int size;

    //adding of linkedlist

    public void addFirst(int data){//static use nahi kiya kyu ki object ke throgh call hoga
          //step 1 = create new node 
        Node newNode = new Node(data);
        size++;

        if(head == null)
        {
           head = tail = newNode;
           return;
        }
       
        //step 2 - newNode next = head
        newNode.next = head;//link

      //step 3 - head = newNode
      head = newNode;
    }

    public void addlast(int data){
        Node newNode = new Node(data);
        size++;
        if(head == null)
        {
             head = tail = newNode;
             return;
        }
        tail.next = newNode;
        tail = newNode;

    }

    //to print 

    public void print(){//travesing
        if(head == null)//new node head is empty
        {
           System.out.println("ll is empty");
           return;
        }
        Node temp = head;//to traverse the linked list
        while(temp != null)//untill the temp not point to the null
        {
    System.out.print(temp.data + "-> ");//display the data of current data
          temp = temp.next;
        }
        System.out.println("null");
    } 
//ADDING LL IN THE MIDDLE 
    public void add(int idx, int data){
        Node newNode = new Node(data);
        size++;
        Node temp = head;
        int i = 0;

        while(i < idx - 1)
        {
            temp = temp.next;
            i++;
        }
        //i = idx - 1 = prev
        newNode.next = temp.next;
        temp.next = newNode;

    }
    //REMOVE LL //
    public int removefirst(){
        if(size == 0)
        {
          System.out.println("LL is empty");
          return Integer.MIN_VALUE;
        }else if(size == 1)
        {
              int val = head.data;
              head = tail = null;
              size = 0;
              return val;
        }
        int val = head.data;
        head = head.next;
        size--;
        return val;
    }

    public static void main(String[] args) {
        
        create ll = new create();//object for linked list
      //  ll.print();
        ll.addFirst(2);
       // ll.print();
        ll.addFirst(1);
        //ll.print();  
        ll.addlast(4);
       // ll.print();
        ll.addlast(5);
        ll.add(2, 3);
        ll.print();
        //System.out.println("size "+ ll.size);
        ll.removefirst();
        ll.print();
    }
    
}
