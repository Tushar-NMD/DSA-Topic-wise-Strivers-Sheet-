//package .vscode.Recursion;
public class printcnt {
    static int count = 0;  // Static variable to track the number

    public static void printNumbers() {
       
        if (count == 4) {  // Base case: stop when n exceeds 3
            return;
        }
        System.out.println(count);  // Print current number
        count++;  // Increment number
        printNumbers();  // Recursive call
    }

    public static void main(String[] args) {
        printNumbers();  // start the recursion

    }   
}
