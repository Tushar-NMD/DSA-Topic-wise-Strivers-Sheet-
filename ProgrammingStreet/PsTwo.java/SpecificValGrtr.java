//package ProgrammingStreet.PsTwo.java;
//Count of digits greater than a specific value
//input = 54321 ; value = 3; Output = 2 Count:

public class SpecificValGrtr {
    public static void main(String[] args) {
        int n = 54321,k=3,count = 0;
        while (n>0)//54321>0 5432>0
        {
            int rem = n%10;//54321%10=1||5432%10=2||543%10=3||54%10=4||5%10=5
            n = n/10;//54321/10=5432||5432/10=543||543/10=54||54/10=5||5/10=0
            if (rem>k)//1!>3||2!>3||3!>3||4>3||5>3
            {
                count++;//1+1=2
                System.out.println(rem);//Value are grtr than spesific 
                
                
            }
           
        }
        System.out.println("Grtr value than specific count is = " +count);//2
    }
    
}
