//package Arrays.java.Patterns.java;
  //GFG//

public class count {
    public static void main(String[] args) {
        
    
     int N = 201;//22074;
     int count = 0;
     int num= N;//2207
     while(N>0){//2207||220
        int lastdigit = N%10;//2207%10=7||220%10=0
        if (lastdigit>0 && num%lastdigit==0) {
            count++;
        }
                
            
        
        N = N/10;
     
     }
     System.out.println(count);
      
    }
}
