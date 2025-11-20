//package Arrays.java.Patterns.java;
          //1 2 3 4 5
          //1 2 3 4
          //1 2 3
          //1 2
          //1

import java.util.Scanner;

public class InvertedNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);//Input
        System.out.println("Enter a Input:");//Input
        int n = sc.nextInt();//Input
        //int n = 5;
        for(int i = 1; i<=n; i++){//1<=5||2<=5
            for(int j = 1; j<=n-i+1; j++){//1<=5-1+1=5 2<=5 3<=5 4<=5 5<=5 to 1<=1
                System.out.print(j+" ");//1 2 3 4 5
            }
            System.out.println();//New line
        }
    }
    
}
