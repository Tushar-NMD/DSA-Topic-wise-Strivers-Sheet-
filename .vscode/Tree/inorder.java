//package .vscode.Tree;
class Node {
    int data;

    Node left;
    Node right;

    public Node(int data){

        this.data = data;
        left = null;
        right = null;
    }

}
public class inorder {
    public static void Inorder(Node root){

         //base case
         if(root == null)
         {
           return;
         }
      //recursively call inorder left
         Inorder(root.left);
      
         System.out.print(root.data + " ");
      //recursively call inoreder right 
         Inorder(root.right);

    }
    public static void main(String args[]){
        Node root = new Node(1);
        root.right = new Node(2);
       root.right.left = new Node(3);
       Inorder(root);

    }
    
}
