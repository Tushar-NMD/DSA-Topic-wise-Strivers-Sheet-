//package Arrays.java.Arr.java.JavaCollection.java.String.java;

public class Palidromr {
   
    public static void main(String[] args) {
        String str= "MADAM";
        //5
        int n = str.length();
        //0<2
        for(int i =0; i<str.length()/2; i++)
        {
            //
            if(str.charAt(i)!=n-i-1)
            {
              System.out.print("Palidrome");
            }
            else
            {
                System.out.print("NOT");
            }
        }
    }
    
}
