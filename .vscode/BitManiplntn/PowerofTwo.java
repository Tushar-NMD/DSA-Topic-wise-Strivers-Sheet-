//package .vscode.BitManiplntn;

public class PowerofTwo {
    public static boolean isPowerofTwo(int n){
        //brute force 
        // while(n != 1)
        // {
        //   if(n % 2 == 1)
        //   {
        //     return false;
        //   }
        //   n = n / 2;
        // }
        // return true;

        //Better Approach
        if(n == 0)
        {
             return false;
        }
        return ((n & (n - 1)) == 0);

    }
    public static void main(String args[]){
        int n = 8;
        System.out.println(isPowerofTwo(n));
    }
    
}
