//package .vscode.Recursion;
public class printntoone {
    //print end to start
    public static void printlasttostart(int N){
    if(N == 0) return;

    System.out.println(N);
    printlasttostart(N - 1);

    }
    //print start to end
    public static void printstarttoend(int n){
        if(n == 5) return;

        System.out.println(n);
        printstarttoend(n + 1);

    }
    public static void main(String args[]){
        printlasttostart(5);
        printstarttoend(0);
    }
    
}
