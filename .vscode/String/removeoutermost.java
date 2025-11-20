//package .vscode.String;
public class removeoutermost {

    public static String removeoutermose(String s){
        StringBuilder sb = new StringBuilder();
    //step1 : if this ')' count--
    int count = 0;
    for(int i = 0; i < s.length(); i++)
    {
         if(s.charAt(i) == ')')
         {
            count--;
         }    
    //step2 : if count != 0 append in sb
         if(count != 0)
         {
            sb.append(s.charAt(i));
         }
    //step3 : if this '('count++
         if(s.charAt(i) == '(')
         {
            count++;
         }
        }
        return sb.toString();
    }
    
    public static void main(String args[]){
        String s = "(()())(())";
       System.out.print(removeoutermose(s));

    }
}
