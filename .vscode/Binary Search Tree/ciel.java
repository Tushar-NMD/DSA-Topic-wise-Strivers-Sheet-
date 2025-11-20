//package .vscode.Binary Search Tree;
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
public class ciel {
    public static int findciel(Node root, int key){
        if(root == null) return -1;
        int ciel = -1;
        while(root != null)
        {
          if(root.data >= key)
          {
            ciel = root.data;
            root = root.left;

          }else{
            root = root.right;
          }
        }
        return ciel;

    }
    public static void main(String args[]){
        int key = 3;
        Node root = new Node(5);
        root.left = new Node(1);
        root.right = new Node(7);
        root.left.right = new Node(2);
        root.left.right.right = new Node(3);
        System.out.println(findciel(root, key));
    }   
}
