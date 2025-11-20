//package .vscode.String;

public class largestodd {
    public static void main(String args[]){
        String s = "52";
        StringBuilder sb = new StringBuilder();
       
       //edge case
       
        for(int i = 0; i < s.length(); i++)
        {
            if(s.charAt(i) % 2 == 1)
            {
               sb.append(s.charAt(i));
            }
        }
      System.out.print(sb.toString());
    }
    
}
