//package .vscode.String;

public class Palidrome {
    public static boolean checkpalidrome(String s){
        //convert in array to faster TC
        char arr[] = s.toCharArray();
        int i = 0, j = arr.length - 1;

        while(i <=  j)
        {
           if(s.charAt(i) != s.charAt(j))
           {
              return false;
           }else{
              i++;
              j--;
           }
        }
          return true;
    }
public static void main(String args[]){

    String s = "madan";
    System.out.print(checkpalidrome(s));
  
  }   
}
