import java.util.Scanner;

public class CountWordInString {
    public static void main(String[] args) {
        //Scanner sc = new Scanner(System.in);
        //String str = sc.nextLine();
        String str = "Welcome to programming world";
        int count = 0;
        int  n = 4;
        n = str.length()-1;//4-1=3
        for (int i = 0; i < n-1; i++)//0 1 2 3
        {
            if ((str.charAt(i)== ' ') &&(str.charAt(i+1)!=' '))//welcome to programming world
             {
                count++;//0 1 2 3 
            }
        }
        System.out.println("THE WORD IN STRING IS:"+count);//3
    }
}
