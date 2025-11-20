//package Arrays.java.Patterns.java;
//A
//B C
//D E F
//G H I J

import java.util.Scanner;

public class PrintChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a value:");
        int n = sc.nextInt();
        //int n = 4; 
        char ch = 'A';//char is for A to Z:
        for(int i = 1; i<=n; i++){//1<=4||2<=4
            for(int j = 1; j<=i; j++){//1<=1||1<=2 2<=2
                System.out.print(ch+ " ");            //A
                ch++;//A B  C   D                    //B C
            }
            System.out.println();//new line||nl

        }
    }
    
}
