//package Arrays.java.Patterns.java;
        //For Spaces//
        //2*(n-1)//
        //star<=i //

import java.util.Scanner;

public class Butterfly {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
           System.out.print("Enter a Value:");
        int n = sc.nextInt();//Input
        //int n = 4;
               // ROW //            //DRY RUN//
        for(int i = 1; i<=n; i++){//1<=4 2<=4 to 4<=4
                //Star//
            for(int j = 1; j<=i; j++){//1<=1||1<=2 2<=2 to 4<=4
                  System.out.print("*");//* * *
                  
            }
                // Spaces//
            for(int j = 1; j<=2*(n-i); j++){//1<=6 to 6<=6||1<=4 to 4<=4
                System.out.print(" ");// s
            }
               //Star//
           for (int j = 1; j <= i; j++) {//1<=1||1<=2 2<=2
              System.out.print("*");//* * *
           }
            System.out.println();//nl
        }
          //for 2nd half//
          for(int i = n; i>=1; i--){//4>=1||3>=1
               //Star//
            for(int j =1; j<=i; j++){//1<=4 to 4<=4||1<=3 to 3<=3
                System.out.print("*");//* * * *
            }
            //Spaces//
             for(int j = 1; j<=2*(n-i); j++){//1<=0
                System.out.print(" ");//0 space
             }
                //Star//
             for (int j= 1; j<=i; j++) {//1<=4 2<=4 to 4<=4
                System.out.print("*");//* * * * 
                
             }
             System.out.println();//nl
          }
    }
    
}
