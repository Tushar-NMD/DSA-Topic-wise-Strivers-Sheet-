//package Arrays.java.Patterns.java;
//Solid Rhombs:       * * * * *
//                  * * * * *
//                * * * * *
//              * * * * *
//            * * * * *

import java.util.Scanner;

public class SolidRhombs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a value:");
        int n = sc.nextInt();//Input
      for (int i = 1; i<=5; i++){//1<=5 to 5<=5
        for(int j = 1; j<=5-i; j++){//1<=4 to 4<=4 || 1<=3 to 3<=3
            System.out.print(" ");//4 space||3 spaces||2 spaces||1 space
        }
        for (int s = 1; s<=5; s++){//1<=5 to 5<=5||
            System.out.print("*");//
        }
        System.out.println();//new line
      }
        
    }
    
}
