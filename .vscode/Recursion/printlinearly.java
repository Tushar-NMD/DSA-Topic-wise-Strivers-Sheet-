//package .vscode.Recursion;
public class printlinearly {
    public static void printlinear(int i, int n){//pass by parameter

        if(i > n) return;//base case

        System.out.println(i);// 1 2 3 4 5

           printlinear(i + 1, n);
    }
    public static void main(String args[]){
      printlinear(1, 05);//pass by paramer value

    }   
}
