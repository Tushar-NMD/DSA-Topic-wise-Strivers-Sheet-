import java.util.Scanner;

public class GCDHCF {
   public static void main(String[] args) {
    System.out.println("Enter the number:");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        //int a =48;
        //int b = 18;
      int  g = 0;//GCD
      for (int i = 1; i < a; i++) //1
      {
        if (a%i==0 && b%i==0) //48%1==0 && 18%1==0 to until GCD not find
        
            g = i;//GCD 6
            
        
      }
      System.out.println("Hcf is:"+g);//FOR GCD/HCF
      int lcm = a*b/g;//FOR LCM THIS LINE WILL ADDED(FARMULA)
      System.out.println("Lcm is:"+lcm);
    }
}
