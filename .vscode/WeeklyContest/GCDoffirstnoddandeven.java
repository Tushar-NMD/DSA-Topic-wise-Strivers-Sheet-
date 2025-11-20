public class GCDoffirstnoddandeven {

    public static int findfirstNoddsumandevensum(int n) {
        // sum of first n odd numbers
        int num = 1;
        int oddsum = 0;
        int evensum = 0;

        for (int i = 0; i < n; i++) {
            oddsum = oddsum + num;
            num = num + 2;
        }

        // sum of first n even numbers
        num = 2;
        for (int i = 0; i < n; i++) {
            evensum = evensum + num;  // fixed here
            num = num + 2;
        }

        return getgcd(oddsum, evensum); // now works
    }

    public static int getgcd(int oddsum, int evensum) {
        int gcd = 1;
        int small = Math.min(oddsum, evensum);

        for (int i = 2; i <= small; i++) {  // <= instead of <
            if (oddsum % i == 0 && evensum % i == 0) {
                gcd = i;
            }
        }
        return gcd;
    }

    public static void main(String args[]) {
        int n = 4;
        System.out.println(findfirstNoddsumandevensum(n));
    }
}
