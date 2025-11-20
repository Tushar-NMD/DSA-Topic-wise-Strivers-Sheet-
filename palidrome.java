import java.util.Scanner;

public class palidrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int num = sc.nextInt();
        //int num = 808;
        int rev = 0;
        int org_num = num;//compare karne ke liye liya hai
        while (num!= 0) {//rev a number wala logic lagega
            rev = rev * 10 + num % 10;
            num = num/10;
            if (rev == org_num) {//compare hoga rev se if condtn is true return rev is palidrome
                System.out.println( "Num is Palidrome:" +rev);
                

    
                
            }
            else{
                System.out.println("Num is not palidrome:" +rev);
            }

            
        }

    }
}
