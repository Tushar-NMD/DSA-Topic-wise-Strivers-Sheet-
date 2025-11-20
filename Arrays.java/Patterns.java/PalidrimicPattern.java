//package Arrays.java.Patterns.java;
   
     //Logic//
    //Spaces
   // one side descending
  // another side ascending 

import java.util.Scanner;

public class PalidrimicPattern {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter a value:");
       int n = sc.nextInt();
         //Outer or Row//
        for(int i = 1; i<=n; i++)//1<=5||2<=5
        {
              //Space//
          for(int j = 1; j<=n-i; j++)//1<=4to4<=4||1<=3to3<=3
          {
             System.out.print(" ");//4spaces||3spaces
          }
             //Number in descending//
          for(int j = i; j>=1; j--)//1>=1||2>=1 1>=1
          {
            System.out.print(j);//4spaces 1 number||3spaces 2 1 num
          }
           //Number in ascending//
          for(int j = 2; j<=i; j++)//2!<=1||2<=2
          {                      
            System.out.print(j);//2 1 2
          }
          System.out.println();//new line
        }
    }
    
}
