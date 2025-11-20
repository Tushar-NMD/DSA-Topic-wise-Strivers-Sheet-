//package .vscode.Recursion;

import java.util.Scanner;

public class printntimes {
   
    public static void printntime(String name, int n){
        if(n == 5) return;//base case

        System.out.println("Tushar");

        printntime(name, n + 1);
    }
    public static void main(String args[]){
        
      printntime("TUshar",0);//pass by parammeter
    }
    
}
