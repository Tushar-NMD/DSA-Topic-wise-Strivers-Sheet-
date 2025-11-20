class Node{
    int data;

    Node left;
    
    Node right;
    
    // Constructor to initialize
    // a node with a given key

  public  Node(int key){
    // Assigns the provided key to
        // the data field of the node
    data = key;

    left = null;

    right = null;

    }
}
public class represention {
    public static void main(String args[]){
        //adding node we need object
         
          // Creates the root node
            // with a key value of 1
        Node root = new Node(1);

         // Creates a left child node for
        // the root with a key value of 2
        Node left = new Node(2);

         // Creates a right child node for
            // the root with a key value of 3
        Node right = new Node(3);

          // Creates a left child node for the right 
            // child of the root with a key value of 5
        root.right.left = new Node(5);
       
    }
    
}
