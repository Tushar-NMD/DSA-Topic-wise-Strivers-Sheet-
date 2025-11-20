//package .vscode.String;

public class charat {
    public static void toprint(String str){
        for(int i = 0; i < str.length(); i++)
        {
           System.out.print(str.charAt(i) + " ");
        }
    }
    public static void main(String args[]){
       
        String firstName = "Tushar";
        String lastName = "Prajapati";
        String fullName = firstName + " " + lastName;
       // System.out.print(fullName.charAt(1));
      toprint(fullName);
    }
    
}
