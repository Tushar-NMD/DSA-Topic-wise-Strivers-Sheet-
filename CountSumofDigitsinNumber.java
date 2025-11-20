public class CountSumofDigitsinNumber {
    public static void main(String[] args) {
        int num = 45678;
      int  sum = 0;
      while (num > 0) {//check the condtn
        sum =   num%10 + sum;//8+0=8 7+8=15 6+15=21 5+21=26 4+26=30
        num = num / 10;//4567 456 45 4 0
        
      }
      System.out.println(sum);//30
    }
}
