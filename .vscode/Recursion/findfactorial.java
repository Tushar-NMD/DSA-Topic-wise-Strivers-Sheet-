//package .vscode.Recursion;
public class findfactorial {
    public static int findfactbyparameter(int n){
        //base case

        if(n == 0)
        {
           return 1;
        }
        return n * findfactbyparameter(n - 1);

    }
    public static void main(String args[]){
        int n = 5;
        System.out.println(findfactbyparameter(n));

    }
    
}
