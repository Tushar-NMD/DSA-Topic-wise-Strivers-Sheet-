public class PrimeInRange {
    public static void main(String[] args) {
        int i, j,count;
        //int sum = 0;Sum of prime no
        
        for ( i = 1; i <=10; i++) //11<=30 Same for 13 17 19 23 29
        {
            count = 0;//0
            for ( j = 1; j <= i; j++)//1<=11 2<=11 3<=11 to 11<=11
            {
                if(i%j==0)//11%1==0 11%2!==0 11%3!==0 to 11%11==0
                count++;//+1+1=2
            }
            if (count==2) //2
            
             System.out.println(i);//11 13 17 19 23 29
             //sum = sum +i;//sum of prime no
             
             
             
                
            
           
        }
       // System.out.println("Sum of Prime Number is="+sum);
    }
}
        
        

        
               
   
