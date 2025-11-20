//package .vscode.Backtracking;
public class printoneton {
    public static void printstarttoend(int n){
        if(n == 0) return;

        printstarttoend(n - 1);//backtrack first

          System.out.println(n);//after backtrack this will printed on output window
    }

    public static void printlastoend(int N){
        if(N == 6) return;

        printlastoend(N + 1);//backtrack 

        System.out.println(N);//after back track it will executedm

    }
    public static void main(String args[]){
      printstarttoend(5);
      printlastoend(0);
    }
    
}
