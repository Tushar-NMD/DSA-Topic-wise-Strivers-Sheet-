//package Leetcode.java;

public class reverse {
    public static void main(String[] args) {
        int x = -123;
        int rev = 0;
        while (x!=0) 
        {
         int ld = x%10;
        // if (rev*10 > Integer.MAX_VALUE|| rev*10<Integer.MIN_VALUE) {
          //  System.out.println("0");
         //}
         rev = (rev*10) + ld;
         x = x/10;
            
        }
        System.out.println(rev);
    }
    
}
