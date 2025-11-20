//package Arrays.java.Arr.java.JavaCollection.java.String.java;

public class segment {
    public static void main(String[] args) {
        String s = "hello, my name is john";
        //countsegment(s)
        System.out.println("SEGMENT COUNT IS ="+countsegment(s));
        
    }
    public static int countsegment(String s)

    {
        int count =0;
       for(int i=0; i<s.length(); i++)
       {
         if((i ==0|| s.charAt(i -1)==' ')&& s.charAt(i)!=' ') 
         {
            count++;
         }
       }
       return count;
    }
    
}
