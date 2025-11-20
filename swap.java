public class swap {
    public static void main(String[] args) {
        int a = 29;
        int b = 89;
        System.out.println("before swapping...  "+a+" "+b);
        //Logic 1

        /*int temp = a;
        a =b;
        a =temp;*/
       // Logic 2
       /*a = a + b;
       b = a - b;
       a = a- b;*/
      // Logic 3
      /*a = a * b;
      b = a / b;
      a = a / b;*/
      //Logic 4
      a = a^b;
      b = a^b;
      a = a^b;

        System.out.println("After swapping "+a+" "+b);
    }

    //System.out.println("After swapping "+a+" "+b);
}
