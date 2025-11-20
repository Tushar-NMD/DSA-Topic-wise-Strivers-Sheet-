//package .vscode.String;
public class largestoddno {
    public static String findlargstoddno(String num){
        //traverse from last why? because if last digit is odd then all are odd
        for(int i = num.length() - 1; i >= 0; i--)
        {
            //play with int SCII value
            int d = num.charAt(i) - '0';
            if(d % 2 == 1)
            {
               return (num.substring(0, i + 1));
            }
        } 
        return "";

    }
    public static void main(String args[]){
       String num = "35427";
       System.out.print(findlargstoddno(num));

    }
    
}
