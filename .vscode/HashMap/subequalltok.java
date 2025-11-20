//package .vscode.HashMap;

public class subequalltok {
    public static int findthelongestarraywithsum(int arr[], int k){
        int n = arr.length;
        int length = 0;
        for(int i = 0; i < n; i++)
        {
          int sum = 0;
          for(int j = 0; j < n; j++)
          {
              sum = sum + arr[j];;

              if(sum == k)
              {
                //length mujhe current window ka lena hai 
                length = Math.max(length, j - i + 1);
              }
          }
        }
        return length;

    }
    public static void main(String args[]){
       int arr[] = {10, 5, 2, 7, 1, -10};
        int k = 15;
    System.out.println("The longest lengh is: "+findthelongestarraywithsum(arr, k));
    }
    
}
