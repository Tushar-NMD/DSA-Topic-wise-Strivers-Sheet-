//package Arrays.java.Patterns.java;

public class InvertedStar {
    public static void main(String[] args) {
        for(int i = 1; i<=5; i++)
        {
          for(int j = 1; j<5-i+1; j++)//(n-i+1)Farmula
          {
            System.out.print(" * ");
          }
          System.out.println();
        }
    }
    
}
