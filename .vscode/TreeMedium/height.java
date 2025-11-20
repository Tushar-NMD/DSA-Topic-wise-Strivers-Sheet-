//package .vscode.TreeMedium;
class TreeNode{
    //make class of node
    int data;
    TreeNode left;
    TreeNode right;
     
    //Intialize the data and left and right pointer by null
    public TreeNode(int data){
        this.data = data;
        left = null;
        right = null;
    }
}
public class height {
    public static int  heightofbinarytree(TreeNode root){
      //base case
      if(root == null) return 0;

      //other wise recursively call the left and right pointer
      //and store their value in interger data type
      int lh = heightofbinarytree(root.left);
      int rh = heightofbinarytree(root.right);

      return 1 + Math.max(lh , rh);

    }
    public static void main(String args[]){
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);
        root.left.left.left = new TreeNode(8);

        System.out.print("I am the height of the tree: " + heightofbinarytree(root));
    }  
}
