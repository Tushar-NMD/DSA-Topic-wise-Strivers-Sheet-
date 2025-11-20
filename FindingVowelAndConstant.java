import java.util.Scanner;

public class FindingVowelAndConstant {
   void count(String str){
    int vowel = 0, consonant = 0;//start me zero rahega 
    str = str.toUpperCase();//convert every word into upper Letter
    for (int i = 0; i < str.length(); i++) {//0<10 1<10 2<10 3<10 4<10 5<10 6<10 7<10 8<10 9<10
        char ch = str.charAt(i);//0-H 1-E 2-L 3-L 4-O 5-W 6-O 7-R 8-L 9-D
        if (ch == 'A' || ch=='E'|| ch=='I'||ch=='O' ||ch=='U') {//H!=condtn E=con L!=Con L!=con O=con W!=con O=con R!=con L!=con D!=con
            vowel++;//1+1+1=3
        }
        else{
            consonant++;//1+1+1+1+1+1+1=7
        }

    }
    System.out.println("Number of vowels:"+vowel);//3
    System.out.println("Number of consonants:"+consonant);//7

   }
        
    
    public static void main(String[] args) {
        FindingVowelAndConstant obj = new FindingVowelAndConstant();
        Scanner sc = new Scanner(System.in);//Input
        System.out.println("Enter Inpurt:");//Enter input
        String str = sc.next();//input
        //String str = "helloworld";
        obj.count(str);//call the funtn
        
        
    }
}
