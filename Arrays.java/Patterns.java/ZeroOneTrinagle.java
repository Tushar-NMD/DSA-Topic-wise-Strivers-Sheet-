//package Arrays.java.Patterns.java;
             //1
             //0 1           
             //1 0 1
             //0 1 0 1
             //1 0 1 0 1

import java.util.Scanner;

public class ZeroOneTrinagle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Input:");
        int n = sc.nextInt();//Input
        //int n = 5;
        for(int i = 1; i<=n; i++){//1<=4 2<=4 to 4<=4
            for(int j = 1; j<=i; j++){//1<=1 1<=2 2<=2
                //Cell number hai matrix ka i,j
                if ((i+j)%2==0) {//1+1%2==0 || 2+1%2!==0 2+2%2==0
                    System.out.print("1 ");//1 1
                }else{
                    System.out.print("0 ");//0
                }
                
            }
            System.out.println();//new line
        }
    }
    
}
