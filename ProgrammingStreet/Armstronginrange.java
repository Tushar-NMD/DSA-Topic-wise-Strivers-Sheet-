//package ProgrammingStreet;

public class Armstronginrange {
    public static void main(String[] args) {
        int a =100, b= 5000;

        
        for(int i=a; i<=b; i++)
        {
            int num =i;
            int sum =0;
          while(num > 0)
          {
            int rem = num%10;
            sum = sum + (rem*rem*rem);
            num = num/10;
          }
          if(sum == i)
          {
            System.out.print(sum+" ");
          }
        }
        
    }
    
}
