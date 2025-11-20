//package ProgrammingStreet.PsTwo.java;

public class SumofSquareofEvnDgts {
    public static void main(String[] args) {
            //DOUBT HAI IS CODE ME//
        int count = 0,sum=0, n = 4;
        for(int i = 0; i<=4; i++)
        
        {
           while (n>0) 
           {
             int rem = n%10;
             if (rem%2==0) 
             {
                sum = rem + (rem*rem);
                n = n/10;
             }

           }
          
        }
        System.out.println("Sum is = " +sum);
    }
    
}
