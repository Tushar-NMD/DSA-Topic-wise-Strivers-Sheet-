//package .vscode.Recursion;
public class fibonacci {
    public static int findfibonacci(int n){
           //base case 
            if (n <= 1) {
                return n;
            }
            //recursively call the function
            return findfibonacci(n - 1) + findfibonacci(n - 2);
        }

public static void main(String args[]){

    int n = 3; // Change this value to get the nth Fibonacci number
    System.out.println("Fibonacci number at position " + n + " is: " + findfibonacci(n));
  }
    
}
