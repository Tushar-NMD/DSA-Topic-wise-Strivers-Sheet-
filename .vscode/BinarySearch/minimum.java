//package .vscode.BinarySearch;

public class minimum {
    public static int mininrotaed(int arr[]){
        int low = 0, high = arr.length - 1;
        int ans = Integer.MAX_VALUE;//to store the min
        while(low <= high)
        {
         int mid = (low + high)/2;
         //that means array is completly sorted
         if(arr[low] <= arr[high])
         {
           ans = Math.min(ans, arr[low]);
           break;
         }
         //update the ans with low
         if(arr[low] <= arr[mid])
         {
           ans = Math.min(ans, arr[low]);
          low = mid + 1;
         }else{//there is no then update with mid 
            ans = Math.min(ans, arr[mid]);
            high = mid - 1;
         }
        }
         return ans;   
    }
   public static void main(String[] args) {
    int arr[] = {1, 2, 3, 4, 5};
    System.out.println(mininrotaed(arr));
   }
}