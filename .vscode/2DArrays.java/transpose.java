//package .vscode.2DArrays.java;

public class transpose {
    public static void main(String args[]){
        int arr[][] = {{1,2,3}, {1,2,3}, {1,2,3}};
        int newarr[][]= new int[arr.length][arr[0].length];
        for(int i= 0; i<arr.length; i++)
        {
         for(int j = i; j<arr[0].length; j++)
         {
          int temp = arr[i][j];
          arr[i][j] = arr[j][i];
          arr[j][i] = temp;

         }
        }
        for(int i= 0; i<arr.length; i++)
        {
         for(int j = 0; j<arr[0].length; j++)
         {
            System.out.print(arr[i][j] + " ");
         }
         System.out.println();
        }

    }
    
}
