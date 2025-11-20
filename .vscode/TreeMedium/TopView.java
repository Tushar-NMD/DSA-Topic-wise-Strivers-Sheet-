//package .vscode.TreeMedium;
import java.util.*;
import java.util.ArrayList;
import java.util.LinkedList;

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
//to store the pairs in the que and hasmap with key and value of horizontal disatance
class Pairs{

    Node node;
    int hd;

    public Pairs(Node node, int hd){
        this.node = node;
        this.hd = hd;

    }
}
public class TopView {
    public static ArrayList<Integer> topview(Node root){
        ArrayList <Integer> topview = new ArrayList<>();
        
        if(root == null) return topview;

        HashMap <Integer,Integer> map = new HashMap<>();

        Queue <Pairs> que = new LinkedList<>();
          que.add(new Pairs(root, 0));
          //LEVEl ORDER TRAVERSAL HAI//
          while(!que.isEmpty())
          {
            Pairs pair = que.poll();
            Node node = pair.node;
            int hd  = pair.hd; 

            if(!map.containsKey(hd)) map.put(hd, node.data);

            if(node.left != null) que.add(new Pairs(node.left, hd - 1));

            if(node.right != null) que.add(new Pairs(node.right, hd + 1));
            
          }
          for (int num : map.values()) {
            topview.add(num);
        }
        return topview;
    }  
    public static void main(String args[]){
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.right.right = new Node(7);
        root.left.right = new Node(5);
        root.left.right.left = new Node(6);

      System.out.print(topview(root));

    }
    
}
