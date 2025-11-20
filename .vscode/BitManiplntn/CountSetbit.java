//package .vscode.BitManiplntn;

public class CountSetbit {
    public static int countsetbit(int n){
        int ans = 0;

        while(n > 0)
        {
          if( n % 2 == 1)
          {
             ans++;
          }
          n = n / 2;
        }
        return ans;
    }
    public  static void main(String args[]){    
    int n = 7;
    System.out.println(countsetbit(n));
    }  
}
