//package .vscode.Recursion;

public class SumofDigit {
    public static int findsumofdigit(int n){
        //base case
        if(n == 0) return 0;

        return (n % 10) + findsumofdigit(n / 10);

    }
    public static void main(String arts[]){
        int n = 9875;
        System.out.print("I am the sum of Total Digit = "+findsumofdigit(n));
    }    
}
