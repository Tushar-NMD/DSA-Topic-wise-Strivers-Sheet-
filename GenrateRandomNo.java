import java.util.Random;

public class GenrateRandomNo {
    public static void main(String[] args) {
      Random rand= new Random();
      int rand_int=rand.nextInt(80);
      System.out.println(rand_int);
    }
}
