//package Arrays.java.Patterns.java;
//    * * * * * Rows = 4
//    *       * Colm = 5
//    *       *
//    * * * * *

import java.util.Scanner;

public class HollowRec {
    public static void main(String[] args) {//DRY RUN//
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter for row:");
        int n = sc.nextInt();//Input 1
        System.out.println("Enter for coloum:");
        int m = sc.nextInt();//Input 2
        //int row = 4, coloum =5;//4 , 5
        for(int i = 1; i<= n; i++){//1<=4||2<=4 to 4<=4
            for(int j = 1; j<=m; j++){//1<=5 2<=5 3<=5 4<=5 5<=5
                if (i==1||i==n||j==1||j==m) {//1==1||1!==4||1==1||1!==5
                    //1==1||1!==4||2!==1||!2==5(OR OPRTR ME SINGLE CONDTN TRUE HAI TO PRINT OTHERWISE GO TO ELSE PART)
                    System.out.print("*");//*****
                }else{
                    System.out.print(" ");
                }
                
            }
            System.out.println();//New line
        }
    }
    
}
