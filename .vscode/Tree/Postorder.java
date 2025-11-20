//package .vscode.Tree;
class Node{
    int data;

    Node left;
    Node right;

    public Node(int data){
        this.data = data;

        left = null;
        right = null;

    }
}
public class Postorder {
    public static void postorder(Node root){

        //base case
        if(root == null)
        {
           return;
        }

        postorder(root.left);
        
        postorder(root.right);

        System.out.print(root.data + " ");

    }
    public static void main(String args[]){
        Node root = new Node(1);
        root.right = new Node(2);
        root.right.left = new Node(3);

        postorder(root);

    }
    
}
