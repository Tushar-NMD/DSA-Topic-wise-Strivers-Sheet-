//package .vscode.SDESheet;
import java.util.*;
public class RemoveElmnt {

    public static int findreomve(int arr[], int val){
        int k = 0;
      for(int i = 0; i < arr.length; i++)
      {
          if(arr[i] != val)
          {
            arr[k] = arr[i];
            k++;
          }
      }
      return k;
    }
    public static void main(String args[]){

        int arr[] = {0, 1, 1, 3, 4, 5};
        int val = 1;
        System.out.println(findreomve(arr, val));
    }
    
}
