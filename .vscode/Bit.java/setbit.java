//package .vscode.Bit.java;

public class setbit {
    public static void main(String[] args) {
        System.out.println(setbit(10, 2));
    
}
public static int setbit(int n, int i)
{
    //1 0 1 0
  // |0 1 0 0
  //  1 1 1 0
   int bitmask = 1<<i;
   return n | bitmask;
   //12
}
    
}
