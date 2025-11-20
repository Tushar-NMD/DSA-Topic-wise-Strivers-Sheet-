import java.util.*;
public class check {
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);

        int row = sc.nextInt();//tkae input 3

        int col = sc.nextInt();//take input 3

        int arr[][] = new int[row][col];

        for(int i = 0; i < arr.length; i++)
        {
         for(int j = 0; j < arr[i].length; j++)
         {
          System.out.print("Enter value"+i + j);
          arr[i][j] = sc.nextInt(); // store the input in array
         }
        }


      
        for(int i = 0; i < arr.length; i++)
        {
         for(int j = 0; j < arr[i].length; j++)
         {
          System.out.print(arr[i][j]+ " ");
         
         }
         System.out.println();
        }
    }
    
}
