//package Arrays.java.Patterns.java;
            // 1 
            // 2 3
            // 3 4 5
            // 5 6 7 8 

import java.util.Scanner;

public class FloydsTriangle {
    public static void main (String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any Input value:");
        int n = sc.nextInt();//Input
        //int n = 4,
        int count = 1;
        for(int i =1; i<=4; i++){//1<=4 || 2<=4 to 4<=4
            for(int j = 1; j<=i; j++){//1<=1 || 1<=2 2<=2 to 4<=4
                System.out.print(count+" "); //1 
                count++;//2 3 to 10          //2 3
            }
            System.out.println();//new line
        }
    }
    
}
