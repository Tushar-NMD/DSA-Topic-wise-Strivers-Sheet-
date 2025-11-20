import java.util.Scanner;

public class SumofFibonacciSer {
    //QS Fibonacci Series 1 1 2 3 5 and their sum =12//

    public static void main(String[] args) {
        System.out.println("Enter the Input:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();//Input
        int a=0, b=1, sum2, sum;//0 1(A FIX HAI O 1)
        sum2 = b;//1
        System.out.print(a+ " " +b+" ");//0 1(FIX HAI) 
        for(int i = 0; i<n; i++)//0<4 1<4 2<4 3<4
        {
           sum = a + b;//0+1=1 1+1=2 1+2=3 2+3=5
           a = b;//1 1 2 3
           b = sum;//1 2 3 5
           System.out.print(sum+  " ");//1  2  3  5
           sum2 = sum2 + sum;//1+1=2 2+2=4 4+3=7 7+5=12
        }
        System.out.println();//nl
        System.out.println("The Sum of Fibonacci Series= "+sum2);//12
        
    }
}