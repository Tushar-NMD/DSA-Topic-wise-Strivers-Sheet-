import java.util.Scanner;

public class PerfectNo {
    public static void main(String[] args) {
        System.out.println("Input");
        int num, /* = 28*/ sum=0;
       
        Scanner sc = new Scanner(System.in);
        num = sc.nextInt();//Input  let 28
        if (num>0) //28>0        
            
       for (int i= 1; i < num; i++)//1<28 2<28 4<28 7<28 14<28
       {
        if (num%i==0)//28%1==0 28%2==0 28%4==0 28%7==0 28%14==0
        {
           sum = sum + i;//0+1=1 1+2=3 3+4=7 7+7=14 14+14=28
        }
       
       }
           
        
        if (sum==num)//28==28
        {
          System.out.println(num+": is a perfect No");//28  
        }else{
            System.out.println(num+": is not a perfect No");
        }

    }
}
