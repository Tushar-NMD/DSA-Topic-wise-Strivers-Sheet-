//package .vscode.String;
public class largestString {
    public static String find(String fruits[]){
    String largest = fruits[0];
    //compare in order  to letter
    for(int i =0; i < fruits.length; i++)
    {
       //compareTO function is imp 
       if(largest.compareTo(fruits[i]) < 0)
       {
         largest = fruits[i];
       }
    }
   return largest;     
}
    public static void main(String args[]){
        String fruits[] = {"apple", "mango","banana"};
             
      System.out.print(find(fruits));
    }
    
}
