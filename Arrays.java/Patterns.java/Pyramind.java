//package Arrays.java.Patterns.java;
//          *
//        * * *
//      * * * * *
//    * * * * * * *

import java.util.Scanner;

public class Pyramind {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any value:");
        int n = sc.nextInt();
            //UPPER HALF//
        for(int i = 1; i<=n; i++){//1<=4 to 4<=4
            for(int j = 1; j<=n-i; j++){//1<=3 
                System.out.print(" ");//single space hai ye
            }
            for(int s = 1; s<=i*2-1; s++){//1<=2-1=1 
                 System.out.print("*");//   *
            }   
            System.out.println();//nl
        }
            //LOWER HALF OF DIAMOND//
        for(int k =n; k>=1; k--){//4>=1  
            for(int l = 1; l<=n-k; l++){//
                System.out.print(" ");
            }
            for(int s2 = 1; s2<=k*2-1; s2++){//1
               System.out.print("*");
            }
            System.out.println();
        }
    }
    
}
