//package .vscode.TreeHard;
//Intialize the class and Construcror
import java.util.*;
import java.util.ArrayList;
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
public class Rootoleaf {
    public static List<List<Integer>> findallpath(TreeNode root){
        List<List<Integer>> result = new ArrayList<>();

        Stack <Integer> st = new Stack<>();
        //pass the argument root and stack and list 

        dfs(root, st, result);
        return result;
    }
    private static void dfs(TreeNode node, Stack<Integer> st , List<List<Integer>> result){
        //edge case
        if(node == null) return;

        st.push(node.data);

        if(node.left == null && node.right == null) 
        {
         result.add(new ArrayList<>(st));
        }
        //recursivelly call the function for left and right
             dfs(node.left, st, result);
             dfs(node.right, st, result);
             //backtrackig
         st.pop();
    }

    public static void main(String args[]){
      //create the tree
      TreeNode root = new TreeNode(1);
      root.left = new TreeNode(2);
      root.right = new TreeNode(3);
      root.left.left = new TreeNode(4);
      root.left.right = new TreeNode(5);

      List<List<Integer>> allpath = findallpath(root);

      for(List<Integer> st : allpath)
      {
        System.out.print(allpath);
      }    
    }   
}
