//package Arrays.java.Patterns.java;
//                1  
//              2  2
//            3   3  3     //Number Pyramid//
//           4  4   4 4
//          5 5   5  5  5

import java.util.Scanner;

public class NumberPyramid {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter any values:");
       int n = sc.nextInt();//Input 
        //int n = 5;
        //For Row//            Dry run n=3;
        for(int i = 1; i<=n; i++)//1<=3 ||2<=3||3<=3
        {
              //spaces//
           for(int j = 1; j<=n-i; j++)//1<=2 2<=2||1<=1||1!<=0
           {
             System.out.print(" ");//2spaces||1spaces||0spaces
           }
           //star
           for(int s = 1; s<=i; s++)//1<=1||1<=2 2<=2||1<=3 to 3<=3
           {
             System.out.print(i+" ");//1number with space||2number with spaces||0spaces
           }
             System.out.println();//new line
        }
        
    }
    
}
