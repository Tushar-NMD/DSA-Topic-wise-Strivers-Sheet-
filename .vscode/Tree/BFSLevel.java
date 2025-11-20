import java.util.*;
import java.util.LinkedList;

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
public class BFSLevel {
    public static void level(TreeNode root){
        //in case if root is null then return 0
        if(root == null)  return;
        
        //use que for storing the value 
        Queue<TreeNode> que = new LinkedList<>();
        que.add(root);

        while(!que.isEmpty())
        {
            //remove from que and print it
           TreeNode node = que.poll();

           System.out.print(node.data + " ");

           if(node.left != null)  que.add(node.left);
           if(node.right != null) que.add(node.right);
        }

    }

    public static void main(String args[]){
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);

        level(root);
    }
}