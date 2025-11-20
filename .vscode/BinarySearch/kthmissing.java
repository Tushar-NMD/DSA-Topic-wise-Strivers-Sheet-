//package .vscode.BinarySearch;

public class kthmissing {
    public static int findthektmissing(int arr[], int k){
        for(int i = 0; i < arr.length; i++)
        {
          if(arr[i] < k)
          {
            k++;
          }
        }
        return k;
    }
    public static void main(String args[]){
        int arr[] = {1,2,3,4};
           int k = 2;
           System.out.println(findthektmissing(arr, k));
    }
    
}
