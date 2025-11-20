//package .vscode.Bit.java;

public class checkoddeven {
    public static void main(String[] args) {
        int n= 13;
        int bitMassk=1;
        //1101 binary of 13
    //  & 0001
     //   0001 last digit is 1   

        if ((n & bitMassk)==0)
        //1 is non zero 
        {
            System.out.println("even");
        }else{
            //odd
            System.out.println("odd");
        }
    }
    
}
