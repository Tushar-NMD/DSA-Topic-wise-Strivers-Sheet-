//package .vscode.String;
import java.util.*;
public class create {
    public static void main(String args[]){
        char arr[] = {'a','b','c','d'};
        //create with the help of string variable
        String str = "abcd";
        //create with the help of new keyword
        String str2 = new String("xyz");
        
        //Strings are IMMUTABLE   
         
        //Taking input from the keyboard
        Scanner sc = new Scanner(System.in);
        String name;
        //sc.next only taking next not after space
       // name = sc.next();
       //sc.nextline() taking whole line even if spaces is occuring
        name =  sc.nextLine();

        System.out.print(name);
    }  
}
