//package .vscode.BitManiplntn;
import java.util.*;
public class Decimaltobnry {
    public static void main(String args[]){
        int num = 1;
        System.out.println(decimaltobinary(num));
    }
    public static String decimaltobinary(int num){
       
        StringBuilder sb = new StringBuilder();
        while(num > 0)
        {
          if(num % 2 == 1)
          {
            sb.append("1");
          }else{
            sb.append("0");
          }
          num = num / 2;
        }
        sb.reverse();//reverse because it store the ans in opposite manner 
        return sb.toString();
    }  
}
