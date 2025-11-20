//package .vscode.Recursion;
public class sumoffirstn {
    public static int findfirstnnosum(int n){
        //base case
        if(n == 0) return 0;

        return n + findfirstnnosum(n - 1);

    }
   
    public static void main(String args[]){
        int n = 4;
       System.out.print(findfirstnnosum(n));
     
    }
    
}
