import java.util.Scanner;

public class palidromeString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String");
        String str = sc.next();
       // String str = "Java";
        String org_String = str;
       String rev = "";
       
       int len = str.length();//Same reverse a string vala logic lagega
       for (int i = len - 1; i >= 0; i--) {//check condtn  3 2 1 0 index
        rev = rev + str.charAt(i);//String me rev ka farmula yaad kar lo 
        
       }
       System.out.println(rev);
       if ( org_String.equals(rev)) {//equal ka sign nahi lagega dot equal lagega
        System.out.println("String is palidrome:" +rev);
        
       }
       else{
        System.out.println("String is not palidrome:" +rev);
       }
    }
}
