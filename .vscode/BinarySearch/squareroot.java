public class squareroot {
    public static int squareroot(int n){
        int ans = 0;
        //brute force
        // for(int i = 1; i <= n; i++)
        // {
        //  if(i * i <= n)
        //  {
        //      ans = i;
        //  }
        // }
        // return ans;
        //binary search
        int  low = 0, high = n;
        while(low <= high)
        {
           int mid = (low + high)/2;
           if(mid * mid <= n)
           {
               low = mid + 1;
           }else{
            high = mid - 1;
           }
        }
        return high;

    }
    public static void main(String args[]){
        int n = 36;
     System.out.println("I am the square root: "+squareroot(n));
    }
    
}
