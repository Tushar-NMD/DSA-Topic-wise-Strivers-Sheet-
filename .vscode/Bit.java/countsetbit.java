//package .vscode.Bit.java;

public class countsetbit {
    public static void main(String[] args) {
        System.out.println(countsetbit(11));
        
    }
    //LEETCODE QUESTION EASY INRVIEW//
    public static int countsetbit(int n){
       int count=0;
        while (n>0) 
        {
            if ((n & 1)!=0) 
            {
                count++;
            }
            n= n>>1;
        } 
        return count;  
    }
    
}
