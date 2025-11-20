//package .vscode.Bit.java;

public class getithbit {
    public static void main(String[] args) {
        int n=13;
        //binary of 13 is 1101

       int i=1;
       //1 1 0 1
     // &0 0 1 0
       //0 0 0 0
       int bitMassk=1<<i;

       if ((n & bitMassk) ==0)
       //bit mask is zero  
       {
        System.out.println("0");
        //0
       }else{
        System.out.println("1");
       }

    }
    
}
