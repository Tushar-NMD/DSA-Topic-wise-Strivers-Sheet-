//package .vscode.BinarySearch;

public class splitarrlarsum {
    public static int ispossible(int arr[], int mid){
        int sum = 0;
        int possible = 1;
        for(int i = 0; i < arr.length; i++)
        {
          if(sum + arr[i] <= mid)
          {
           sum = sum + arr[i];
          }else{
            possible++;
            sum = arr[i];
          }
        }
            return possible;
    }
    public static int findans(int arr[], int k){
        int max = 0, min = 0;
        for(int i = 0; i < arr.length; i++)
        {
          max = Math.max(max, arr[i]);
          min = min + arr[i];
        }
        int low = max, high = min;

        while(low <= high)
        {
            int mid = (low + high)/2;
            int check = ispossible(arr, mid);
            if(check > k)
            {
               low = mid + 1;
            }else{
                high = mid - 1;
            }
        }
        return low;

    }
    public static void main(String args[]){
        int arr[] = {10, 20, 30, 40};
        int k = 2;
        System.out.print(findans(arr, k));

    }
    
}
