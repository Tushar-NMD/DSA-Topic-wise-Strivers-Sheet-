import java.util.Scanner;

public class reverseaNo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
       //int num = 8976;
        int rev = 0;//abhi kuch nhi hua hai so rev = 0 hamesha rahega
       while(num!= 0) {//condition check hoga 
        rev = rev * 10 + num % 10;//con true hai to rev ka farmula apply hoga
        num = num / 10;//num ko store karega farmula hai divide by ten
        
       }

        System.out.println("reverse num is :" +rev);//niche rev aaega jab upar ka kaam nipata lega
            
        
        
    }
}
