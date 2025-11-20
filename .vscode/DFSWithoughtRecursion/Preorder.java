//package .vscode.DFSWithoughtRecursion;
import java.util.*;
import java.util.Stack;
class TreeNode{
    
    int data;

    TreeNode left;
    TreeNode right;

    public TreeNode(int data){

        this.data = data;
        left = null;
        right = null;
    }
}
public class Preorder {
    public static void preorder(TreeNode root){ //[Root Left Right]
        if(root == null)  return;

        Stack<TreeNode> st = new Stack<>();
         st.push(root);

         while(!st.isEmpty())
         {
            TreeNode node= st.pop();

            System.out.print(node.data + " ");

            if(node.right != null)  st.push(node.right);
            if(node.left != null)  st.push(node.left);
         }
    }
    public static void main(String args[]){
       TreeNode root  = new TreeNode(1);
         root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);
        
        preorder(root);
    }
    
}
