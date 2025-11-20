public class reverseString {
    public static void main(String[] args) {
        String str = "ABCDEF jk";//chartectr hai isliye string liya
        String rev = "";//empty rakho
        int length = str.length();//char ka length dekh lo =6 hai
        for (int i = length - 1; i >= 0; i--) {//condtn check hoga 5 4 3 2 1 0 index
            rev = rev + str.charAt(i);//index 5  4  3  2  1  0 = FEDCBA
            
        }
        System.out.println(rev);//FEDBCA
    }
}
