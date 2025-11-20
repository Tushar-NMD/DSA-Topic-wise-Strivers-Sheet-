//package ProgrammingStreet.PsTwo.java;

import java.util.Scanner;

public class AllDivofTwonoProd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number1:");
        int number1 = sc.nextInt();
        System.out.println("Enter number2:");
        int number2 = sc.nextInt();
        //int number1 = 6;
        //int number2 = 10;
        int prod = number1*number2;//Let 6*10=60
        int j = prod;//60
        for(int i = 1; i<=j; i++)//1<=60 2<=60 3<=60 4<=60 5<=60
        {                        //7<=60 8<=60 to 60<=60
           if (j%i==0) //60%1==0 60%2==0 60%3==0 60%4==0 60%5==0
           {           //60%7!==0 60%8!==0 to 60%60==0
            System.out.print(i+ " ");//1 2 3 4 5 to 60;
            
           }
           
        }
        
    }
    
}
