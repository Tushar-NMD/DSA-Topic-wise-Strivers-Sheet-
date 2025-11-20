//package ProgrammingStreet.PsTwo.java;

import java.util.Scanner;

public class SumoFFrstNeven {
    public static void main(String[] args) {
        System.out.println("Enter a num: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        //int n = 4
        int sum=0;
        for(int i = 0; i<=n; i++)//0 1<=4 2<=4 3<=4 4<=4
        {
            sum = sum + 2*i;//0+2*0=0||0+2*1=2||2+2*2=6||6+2*3=12||12+2*4=20

        }
        System.out.println("Sum of first n even num is = " +sum);

    }
    
}
