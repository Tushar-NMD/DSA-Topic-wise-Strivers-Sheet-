//package Arrays.java.Arr.java.JavaCollection.java.String.java;

public class LargestString {
    public static void main(String[] args) {
        String str[] = {"Tushar","Prajapati","Kumar"};
        String largest = str[0];
        for(int i = 0; i<str.length; i++){
             if (largest.compareTo(str[i])<0) {
                //XYZ.compareTO()//FUNCTION USED
                largest = str[i];
             }
        }
        System.out.println(largest);
    }   
}
